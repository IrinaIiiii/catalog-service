package ru.continent.catalog_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.continent.catalog_service.model.dto.CategoryDto;
import ru.continent.catalog_service.model.dto.ProductSupplierDto;
import ru.continent.catalog_service.model.entity.Category;
import ru.continent.catalog_service.model.entity.ProductSupplier;

@Mapper(componentModel="spring")
public interface ProductSupplierMapper {

    public abstract ProductSupplier toEntity(ProductSupplierDto productSupplierDto);

    public abstract ProductSupplierDto toDto(ProductSupplier productSupplier);
}
