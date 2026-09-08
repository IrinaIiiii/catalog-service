package ru.continent.catalog_service.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.catalog_service.mapper.SupplierMapper;
import ru.continent.catalog_service.model.dto.SupplierDto;
import ru.continent.catalog_service.model.entity.Category;
import ru.continent.catalog_service.model.entity.Supplier;
import ru.continent.catalog_service.repository.SupplierRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;

//    POST /suppliers — создание поставщика
//    GET /suppliers — список поставщиков
//    GET /suppliers/{id} — получение поставщика по id
//    POST /products/{id}/suppliers — привязка поставщика к товару
//    GET /products/{id}/suppliers — список поставщиков товара

    @Transactional
    public void saveSupplier(SupplierDto supplierDto){
        Supplier supplier = supplierMapper.toEntity(supplierDto);
        supplierRepository.save(supplier);
    }

    @Transactional
    public List<SupplierDto> getListSupplier(){
        List<Supplier> list = supplierRepository.findAll();
        return list.stream()
                .map(supplierMapper::toDto)
                .toList();
    }

    @Transactional
    public SupplierDto getSupplier(UUID id){
        Optional<Supplier> optional = supplierRepository.findById(id);
        Supplier supplier = optional.orElseThrow(EntityNotFoundException::new);
        return supplierMapper.toDto(supplier);
    }
}
