package ru.continent.catalog_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TreeCategoriesDto {

    private UUID id;
    private String name;
    private List<TreeCategoriesDto> listDaughterCategories;

}
