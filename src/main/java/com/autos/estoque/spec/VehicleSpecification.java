package com.autos.estoque.spec;

import com.autos.estoque.entity.Vehicle;
import com.autos.estoque.entity.VehicleStatus;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class VehicleSpecification {

    public static Specification<Vehicle> filter(
            Long brandId,
            Long modelId,
            Integer year,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            VehicleStatus status
    ) {
        return (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (brandId != null) {
                predicates.getExpressions().add(cb.equal(root.get("brand").get("id"), brandId));
            }
            if (modelId != null) {
                predicates.getExpressions().add(cb.equal(root.get("model").get("id"), modelId));
            }
            if (year != null) {
                predicates.getExpressions().add(cb.equal(root.get("year"), year));
            }
            if (minPrice != null) {
                predicates.getExpressions().add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            }
            if (maxPrice != null) {
                predicates.getExpressions().add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            }
            if (status != null) {
                predicates.getExpressions().add(cb.equal(root.get("status"), status));
            }

            return predicates;
        };
    }
}
