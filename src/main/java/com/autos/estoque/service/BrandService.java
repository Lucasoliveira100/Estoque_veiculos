package com.autos.estoque.service;

import com.autos.estoque.dto.BrandDTO;
import com.autos.estoque.entity.Brand;
import com.autos.estoque.repository.BrandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public Brand create(BrandDTO dto) {
        if (brandRepository.existsByNameIgnoreCase(dto.name())) {
            throw new IllegalArgumentException("Marca já existente");
        }
        Brand b = new Brand();
        b.setName(dto.name());
        return brandRepository.save(b);
    }

    public List<Brand> list() {
        return brandRepository.findAll();
    }

    public Brand get(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Marca não encontrada"));
    }

    public Brand update(Long id, BrandDTO dto) {
        Brand b = get(id);
        b.setName(dto.name());
        return brandRepository.save(b);
    }

    public void delete(Long id) {
        brandRepository.delete(get(id));
    }
}

