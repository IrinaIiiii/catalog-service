package ru.continent.catalog_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.continent.catalog_service.model.dto.CategoryDto;
import ru.continent.catalog_service.model.dto.ProductDto;
import ru.continent.catalog_service.model.entity.Category;
import ru.continent.catalog_service.model.entity.Product;

import java.util.UUID;

@Mapper(componentModel="spring")
public interface ProductMapper {

    @Mapping(source = "categoryID", target = "category", qualifiedByName = "categoryIDtocategory")
    public Product toEntity(ProductDto productDto);

    @Mapping(source = "category", target = "categoryID", qualifiedByName = "categoryToCategoryId")
    public ProductDto toDto(Product product);


    @Named("categoryIDtocategory")
    default Category categoryIDtocategory(UUID categoryID){
        return Category.builder()
                .id(categoryID)
                .build();
    }

    @Named("categoryToCategoryId")
    default UUID categoryToCategoryId (Category category){
        return category.getId();
    }



}
