package com.autos.estoque.dto;

import jakarta.validation.constraints.NotBlank;

public record BrandDTO(Long id, @NotBlank String name) {}
