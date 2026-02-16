package ru.continent.catalog_service.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
//
//id: UUID
//sku: String (уникальный, NotNull, pattern: /^[A-Z0-9-]+$/)
//name: String (NotBlank, max 255)
//description: Text
//price: BigDecimal (positive)
//currency: String (ISO code, default "EUR")
//category: Category (ManyToOne)
//createdAt: Instant
//updatedAt: Instant
//available: boolean

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "productes")
@Builder
public class Product {
    private UUID id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private String currency;
    private Category category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean available;



}
