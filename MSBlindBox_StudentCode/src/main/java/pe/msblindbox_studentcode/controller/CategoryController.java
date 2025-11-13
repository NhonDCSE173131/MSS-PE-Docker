package pe.msblindbox_studentcode.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.msblindbox_studentcode.entity.BlindBoxCategory;
import pe.msblindbox_studentcode.service.ICategoryService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories")
public class CategoryController {

    private final ICategoryService service;

    // GET list (public)
    @GetMapping({"", "/"})
    public ResponseEntity<List<BlindBoxCategory>> list() {
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}