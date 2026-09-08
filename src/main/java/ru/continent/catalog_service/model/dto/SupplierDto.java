package ru.continent.catalog_service.model.dto;


import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class SupplierDto {

    private UUID id;

    @NotNull(message = "отсутствует название категории")
    private String name;

    @NotNull(message = "отсутствует название категории")
    private String email;

    @NotNull(message = "отсутствует название категории")
    private String phone ;

}
