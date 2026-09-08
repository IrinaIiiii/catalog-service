package ru.continent.catalog_service.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.catalog_service.mapper.ProductSupplierMapper;
import ru.continent.catalog_service.model.dto.ProductSupplierDto;
import ru.continent.catalog_service.model.entity.ProductSupplier;
import ru.continent.catalog_service.repository.ProductSupplierRepository;
import ru.continent.catalog_service.repository.SupplierRepository;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductSupplierService {

        private final ProductSupplierRepository productSupplierRepository;
        private final ProductSupplierMapper productSupplierMapper;
        private final ProductService productService;


        @Transactional
        public void saveProductSupplier(ProductSupplierDto productSupplierDto){
                ProductSupplier productSupplier = new ProductSupplier();
                productSupplier = productSupplierMapper.toEntity(productSupplierDto);
                productSupplierRepository.save(productSupplier);
        }
}
