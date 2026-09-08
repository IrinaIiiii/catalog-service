package ru.continent.catalog_service.mapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.continent.catalog_service.model.dto.CategoryDto;
import ru.continent.catalog_service.model.entity.Category;


import java.util.UUID;

import static org.springframework.http.codec.ServerSentEvent.builder;

@Mapper(componentModel="spring")
public interface CategoryMapper {

    @Mapping(source = "categoryID", target = "parent", qualifiedByName = "categoryIDtocategory")
    public Category toEntity(CategoryDto categoryDto);

    @Mapping(source = "parent", target = "categoryID", qualifiedByName = "categoryToCategoryId")
    public CategoryDto toDto(Category category);

    @Named("categoryIDtocategory")
    default Category categoryIDtocategory(UUID categoryID){
        if (categoryID == null) {
            return null;
        }
        return Category.builder()
                .id(categoryID)
                .build();
    }

    @Named("categoryToCategoryId")
    default UUID categoryToCategoryId (Category category){
        if (category == null) {
            return null;
        }
           return category.getId();
    }



}
