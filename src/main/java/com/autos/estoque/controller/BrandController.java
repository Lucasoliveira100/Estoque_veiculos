package com.autos.estoque.controller;

import com.autos.estoque.dto.BrandDTO;
import com.autos.estoque.entity.Brand;
import com.autos.estoque.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService service;

    public BrandController(BrandService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Brand> create(@RequestBody @Validated BrandDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public List<Brand> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Brand get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Brand update(@PathVariable Long id, @RequestBody @Validated BrandDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
