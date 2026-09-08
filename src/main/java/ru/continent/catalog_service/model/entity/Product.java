package ru.continent.catalog_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.continent.catalog_service.model.enums.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
//
//id: UUID
//sku: String (����������, NotNull, pattern: /^[A-Z0-9-]+$/)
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
@Table(name = "products")
@Builder
public class Product {

//
//    id: UUID
//    name: String
//    description: String
//    categoryId: UUID (foreign key on category)
//    price: BigDecimal
//    status: ACTIVE | DISABLED
//    createdAt: Instant
//
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable=false, length = 255)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price", nullable=false)
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "product_status")
    private ProductStatus productStatus;

    @ManyToMany
    @JoinTable(name = "product_supplier",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "supplier_id"))
    private List<Supplier> listSupplier = new ArrayList<>();

}
