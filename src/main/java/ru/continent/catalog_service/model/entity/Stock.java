package ru.continent.catalog_service.model.entity;

//id: UUID
//product: Product (OneToOne)
//quantity: int (>=0)
//warehouseLocation: String (optional)
//reserved: int (>=0) // for reserved stock in orders


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "stockes")
@Builder
public class Stock {

    private UUID id;
    private Product product;
    private Integer quantity;
    private String warehouseLocation;
    private Integer reserved;


}
