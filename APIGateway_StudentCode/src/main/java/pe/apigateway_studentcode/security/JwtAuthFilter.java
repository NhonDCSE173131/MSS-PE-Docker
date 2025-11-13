package pe.apigateway_studentcode.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.security.Key;

@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    private final Key key;

    public JwtAuthFilter(@Value("${app.jwt.secret}") String b64Secret) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(b64Secret));
    }

    @Override public int getOrder() { return -1; }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        var req = exchange.getRequest();
        final String path = req.getURI().getPath();     // ví dụ: /api/blindboxes
        final HttpMethod m = req.getMethod();           // enum HttpMethod

        // 1) Các API GET public theo ĐỀ
        boolean isPublic =
                (m == HttpMethod.GET && (
                        path.startsWith("/api/blindboxes") ||
                                path.startsWith("/api/categories") ||
                                path.startsWith("/api/brands")
                ))
                        // Accounts (login/health) luôn public
                        || path.startsWith("/api/accounts");

        // 2) Các API bắt buộc ADMIN theo ĐỀ
        boolean needsAdmin =
                // mọi write lên blindboxes (dù có / hay không)
                (path.startsWith("/api/blindboxes") &&
                        (m == HttpMethod.POST || m == HttpMethod.PUT || m == HttpMethod.DELETE))
                        // brand stats tăng/giảm
                        || (m == HttpMethod.PUT && path.matches("^/api/brands/\\d+/stats/(increase|decrease)$"));

        // → GET public thì cho qua thẳng
        if (isPublic && !needsAdmin) return chain.filter(exchange);

        // Các path còn lại cần token (riêng write blindboxes + stats cần admin)
        String auth = req.getHeaders().getFirst("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(auth.substring(7))
                    .getBody();

            if (needsAdmin) {
                Object roleObj = claims.get("role"); // JWT bạn đưa có {"role":1} — đúng
                int role = (roleObj instanceof Integer)
                        ? (Integer) roleObj
                        : Integer.parseInt(roleObj.toString());
                if (role != 1) {
                    exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                    return exchange.getResponse().setComplete();
                }
            }
            return chain.filter(exchange);
        } catch (Exception ex) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }
}