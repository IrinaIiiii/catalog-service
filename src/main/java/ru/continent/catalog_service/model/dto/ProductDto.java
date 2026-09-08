package ru.continent.catalog_service.model.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.continent.catalog_service.model.entity.Category;
import ru.continent.catalog_service.model.enums.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductDto {

    //
//    id: UUID
//    name: String
//    description: String
//    categoryId: UUID (foreign key on category)
//    price: BigDecimal
//    status: ACTIVE | DISABLED
//    createdAt: Instant
//

    private UUID id;

    @NotNull(message = "отсутствует название категории")
    @Size(message = "максимальная длина 300 символов", max = 300)
    private String name;

    @Size(message = "максимальная длина 300 символов", max = 1300)
    private String description;

    private BigDecimal price;

    private UUID categoryID;
    private LocalDateTime createdAt;

    private ProductStatus productStatus;

}
