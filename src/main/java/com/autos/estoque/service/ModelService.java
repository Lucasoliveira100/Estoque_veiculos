package com.autos.estoque.service;

import com.autos.estoque.dto.ModelDTO;
import com.autos.estoque.entity.Brand;
import com.autos.estoque.entity.Model;
import com.autos.estoque.exception.NotFoundException;
import com.autos.estoque.repository.BrandRepository;
import com.autos.estoque.repository.ModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelService {

    private final ModelRepository modelRepository;
    private final BrandRepository brandRepository;

    public ModelService(ModelRepository modelRepository, BrandRepository brandRepository) {
        this.modelRepository = modelRepository;
        this.brandRepository = brandRepository;
    }

    public Model create(ModelDTO dto) {
        Brand brand = brandRepository.findById(dto.getBrandId())
                .orElseThrow(() -> new NotFoundException("Marca não encontrada com id " + dto.getBrandId()));

        Model model = new Model();
        model.setName(dto.getName());
        model.setBrand(brand);
        return modelRepository.save(model);
    }

    public List<Model> list() {
        return modelRepository.findAll();
    }

    public Model get(Long id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Modelo não encontrado com id " + id));
    }

    public Model update(Long id, ModelDTO dto) {
        Model model = get(id);

        if (dto.getName() != null && !dto.getName().isBlank()) {
            model.setName(dto.getName());
        }

        if (dto.getBrandId() != null) {
            Brand brand = brandRepository.findById(dto.getBrandId())
                    .orElseThrow(() -> new NotFoundException("Marca não encontrada com id " + dto.getBrandId()));
            model.setBrand(brand);
        }

        return modelRepository.save(model);
    }

    public void delete(Long id) {
        Model model = get(id);
        modelRepository.delete(model);
    }
}
