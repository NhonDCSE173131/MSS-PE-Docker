package pe.msblindbox_studentcode.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.msblindbox_studentcode.dto.BlindBoxViewDTO;
import pe.msblindbox_studentcode.dto.UpsertBlindBoxRequest;
import pe.msblindbox_studentcode.service.IBlindBoxService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/blindboxes")
public class BlindBoxController {

    private final IBlindBoxService service;

    // GET list (public) – bắt cả "" và "/" để tránh 404 do dấu /
    @GetMapping({"", "/"})
    public ResponseEntity<List<BlindBoxViewDTO>> list() {
        return ResponseEntity.ok(service.list());
    }

    // Healthcheck – để Gateway kiểm nhanh
    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    // Admin-only (Gateway/Service sẽ chặn)
    @PostMapping({"", "/"})
    public ResponseEntity<BlindBoxViewDTO> add(@Valid @RequestBody UpsertBlindBoxRequest req) {
        return ResponseEntity.ok(service.add(req));
    }

    // Admin-only
    @PutMapping("/{id}")
    public ResponseEntity<BlindBoxViewDTO> update(@PathVariable Integer id,
                                                  @Valid @RequestBody UpsertBlindBoxRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    // Admin-only
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}