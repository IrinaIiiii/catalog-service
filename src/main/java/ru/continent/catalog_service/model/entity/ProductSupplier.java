package ru.continent.catalog_service.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "product_supplier")
@Builder
public class ProductSupplier {

//
//    id: UUID
//    productId: UUID
//    supplierId: UUID (foreign key on supplier)
//    supplierPrice: BigDecimal
//    leadTimeDays: in

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name = "product_id", nullable=false)
    private UUID productId;

    @Column(name = "supplier_id", nullable=false)
    private UUID supplierId;

    @Column(name = "supplier_price", nullable=false)
    private BigDecimal supplierPrice;

    @Column(name = "lead_time_Days", nullable=false)
    private Integer leadTimeDays;



}
