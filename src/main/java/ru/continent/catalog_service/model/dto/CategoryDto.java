package ru.continent.catalog_service.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CategoryDto {

    private UUID id;

    @NotNull(message = "отсутствует название категории")
    @Size(message = "максимальная длина 300 символов", max = 300)
    private String name;

    private UUID  categoryID;
}
