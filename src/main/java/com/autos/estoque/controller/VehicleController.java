package com.autos.estoque.controller;

import com.autos.estoque.dto.VehicleDTO;
import com.autos.estoque.entity.Vehicle;
import com.autos.estoque.entity.VehicleStatus;
import com.autos.estoque.service.VehicleService;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Vehicle> create(@RequestBody @Validated VehicleDTO dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }

    @GetMapping
    public Page<Vehicle> search(
            @RequestParam(required = false) Long brandId,
            @RequestParam(required = false) Long modelId,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) VehicleStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort srt = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",desc")) srt = srt.descending();
        Pageable pageable = PageRequest.of(page, size, srt);
        return service.search(brandId, modelId, year, minPrice, maxPrice, status, pageable);
    }

    @GetMapping("/{id}")
    public Vehicle get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Long id, @RequestBody @Validated VehicleDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
