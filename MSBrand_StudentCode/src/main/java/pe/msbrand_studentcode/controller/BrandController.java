package pe.msbrand_studentcode.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.msbrand_studentcode.dto.BrandDTO;
import pe.msbrand_studentcode.service.IBrandService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/brands")
public class BrandController {

    private final IBrandService brandService;

    /** Public: list all brands */
    @GetMapping({"", "/"})
    public ResponseEntity<List<BrandDTO>> list() {
        return ResponseEntity.ok(brandService.findAll());
    }

    /** Public: get brand by id */
    @GetMapping("/{id}")
    public ResponseEntity<BrandDTO> get(@PathVariable Integer id) {
        return ResponseEntity.ok(brandService.findById(id));
    }

    /** Healthcheck (tiện debug Gateway) */
    @GetMapping("/health")
    public String health() { return "OK"; }

    /** Admin-only (Gateway sẽ chặn quyền): tăng thống kê khi add BlindBox */
    @PutMapping("/{id}/stats/increase")
    public ResponseEntity<Void> inc(@PathVariable Integer id) {
        brandService.increaseStat(id);
        return ResponseEntity.noContent().build();
    }

    /** Admin-only (Gateway sẽ chặn quyền): giảm thống kê khi delete/đổi brand */
    @PutMapping("/{id}/stats/decrease")
    public ResponseEntity<Void> dec(@PathVariable Integer id) {
        brandService.decreaseStat(id);
        return ResponseEntity.noContent().build();
    }
}