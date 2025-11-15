package com.autos.estoque.dto;

import com.autos.estoque.entity.VehicleStatus;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record VehicleDTO(
        Long id,
        @NotNull Long brandId,
        @NotNull Long modelId,
        @Min(1900) @Max(2100) @NotNull Integer year,
        @NotBlank String color,
        @DecimalMin("0.0") @NotNull BigDecimal price,
        @Min(0) @NotNull Integer mileageKm,
        @NotNull VehicleStatus status
) {}
