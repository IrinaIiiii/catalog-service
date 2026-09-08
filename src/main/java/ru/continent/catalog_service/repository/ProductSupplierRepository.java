package ru.continent.catalog_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import ru.continent.catalog_service.model.entity.Product;
import ru.continent.catalog_service.model.entity.ProductSupplier;

import java.util.UUID;

@Repository
public interface ProductSupplierRepository extends JpaRepository<ProductSupplier, UUID>, JpaSpecificationExecutor<ProductSupplier> {
}
