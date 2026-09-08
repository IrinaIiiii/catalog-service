package ru.continent.catalog_service.mapper;

import org.springframework.stereotype.Component;
import ru.continent.catalog_service.model.dto.SupplierDto;
import ru.continent.catalog_service.model.entity.Supplier;

@Component
public class SupplierMapper {

    public SupplierDto toDto(Supplier supplier){
        SupplierDto supplierDto = new SupplierDto();
        supplierDto.setId(supplier.getId());
        supplierDto.setEmail(supplier.getEmail());
        supplierDto.setPhone(supplier.getPhone());
        supplierDto.setName(supplier.getName());
        return supplierDto;
    }

    public Supplier toEntity(SupplierDto supplierDto) {
        return Supplier.builder()
                .id(supplierDto.getId())
                .email(supplierDto.getEmail())
                .name(supplierDto.getName())
                .phone(supplierDto.getPhone())
                .build();
    }


}
