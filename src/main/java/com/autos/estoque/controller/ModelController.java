package com.autos.estoque.controller;

import com.autos.estoque.dto.ModelDTO;
import com.autos.estoque.entity.Model;
import com.autos.estoque.service.ModelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/models")
public class ModelController {

    private final ModelService service;

    public ModelController(ModelService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Model> create(@RequestBody @Validated ModelDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public List<Model> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Model get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Model update(@PathVariable Long id, @RequestBody @Validated ModelDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
