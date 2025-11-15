package com.autos.estoque.service;

import com.autos.estoque.dto.VehicleDTO;
import com.autos.estoque.entity.*;
import com.autos.estoque.repository.BrandRepository;
import com.autos.estoque.repository.ModelRepository;
import com.autos.estoque.repository.VehicleRepository;
import com.autos.estoque.spec.VehicleSpecification;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final BrandRepository brandRepository;
    private final ModelRepository modelRepository;

    public VehicleService(VehicleRepository vehicleRepository,
                          BrandRepository brandRepository,
                          ModelRepository modelRepository) {
        this.vehicleRepository = vehicleRepository;
        this.brandRepository = brandRepository;
        this.modelRepository = modelRepository;
    }

    public Vehicle create(VehicleDTO dto) {
        Brand brand = brandRepository.findById(dto.brandId())
                .orElseThrow(() -> new IllegalArgumentException("Marca não encontrada"));
        Model model = modelRepository.findById(dto.modelId())
                .orElseThrow(() -> new IllegalArgumentException("Modelo não encontrado"));

        Vehicle v = new Vehicle();
        v.setBrand(brand);
        v.setModel(model);
        v.setYear(dto.year());
        v.setColor(dto.color());
        v.setPrice(dto.price());
        v.setMileageKm(dto.mileageKm());
        v.setStatus(dto.status());
        return vehicleRepository.save(v);
    }

    public Page<Vehicle> search(Long brandId,
                                Long modelId,
                                Integer year,
                                java.math.BigDecimal minPrice,
                                java.math.BigDecimal maxPrice,
                                VehicleStatus status,
                                Pageable pageable) {
        var spec = VehicleSpecification.filter(brandId, modelId, year, minPrice, maxPrice, status);
        return vehicleRepository.findAll(spec, pageable);
    }

    public Vehicle get(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado"));
    }

    public Vehicle update(Long id, VehicleDTO dto) {
        Vehicle v = get(id);
        Brand brand = brandRepository.findById(dto.brandId())
                .orElseThrow(() -> new IllegalArgumentException("Marca não encontrada"));
        Model model = modelRepository.findById(dto.modelId())
                .orElseThrow(() -> new IllegalArgumentException("Modelo não encontrado"));
        v.setBrand(brand);
        v.setModel(model);
        v.setYear(dto.year());
        v.setColor(dto.color());
        v.setPrice(dto.price());
        v.setMileageKm(dto.mileageKm());
        v.setStatus(dto.status());
        return vehicleRepository.save(v);
    }

    public void delete(Long id) {
        vehicleRepository.delete(get(id));
    }
}
