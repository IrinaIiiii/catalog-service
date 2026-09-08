package ru.continent.catalog_service.model.dto;


import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductSupplierDto {

    private UUID id;

    private UUID productId;

    private UUID supplierId;

    private BigDecimal supplierPrice;

    private Integer leadTimeDays;
}
