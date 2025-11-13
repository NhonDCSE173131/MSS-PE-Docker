package pe.msbrand_studentcode.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.msbrand_studentcode.dto.BrandBlindBoxUpsertRequest;
import pe.msbrand_studentcode.service.IBrandBlindBoxService;

@RestController
@RequiredArgsConstructor
public class BrandBlindBoxController {

    private final IBrandBlindBoxService service;

    /** INTERNAL: BlindBox service gọi để đồng bộ mirror */
    @PostMapping("/api/brands/blindboxes")
    public ResponseEntity<Void> upsert(@RequestBody BrandBlindBoxUpsertRequest req){
        service.upsert(req);
        return ResponseEntity.noContent().build();
    }

    /** INTERNAL: xoá mirror theo blindBoxId nguồn */
    @DeleteMapping("/api/brands/blindboxes/{blindBoxId}")
    public ResponseEntity<Void> delete(@PathVariable Integer blindBoxId){
        service.delete(blindBoxId);
        return ResponseEntity.noContent().build();
    }
}