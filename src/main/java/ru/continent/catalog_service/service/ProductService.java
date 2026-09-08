package ru.continent.catalog_service.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import ru.continent.catalog_service.mapper.ProductMapper;
import ru.continent.catalog_service.mapper.SupplierMapper;
import ru.continent.catalog_service.model.dto.ProductDto;
import ru.continent.catalog_service.model.dto.ProductSupplierDto;
import ru.continent.catalog_service.model.dto.SupplierDto;
import ru.continent.catalog_service.model.entity.Category;
import ru.continent.catalog_service.model.entity.Product;
import ru.continent.catalog_service.model.entity.ProductSupplier;
import ru.continent.catalog_service.model.entity.Supplier;
import ru.continent.catalog_service.model.enums.ProductStatus;
import ru.continent.catalog_service.repository.ProductRepository;
import ru.continent.catalog_service.repository.ProductSupplierRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

//
//    POST /products — создание нового товара в системе
//    GET /products/{id} — получение товара по id
//    GET /products — поиск и фильтрация товаров
//    PUT /products/{id} — полное обновление товара
//    PATCH /products/{id}/status — изменение статуса товара (активен/отключен)

//    POST /products/{id}/suppliers — привязка поставщика к товару
//    GET /products/{id}/suppliers — список поставщиков товара

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final SupplierMapper supplierMapper;
    private final ProductSupplierRepository productSupplierRepository;

    @Transactional
    public ProductDto getProduct (UUID id){
        Optional<Product> optional = productRepository.findById(id);
        Product product =  optional.orElseThrow(EntityNotFoundException::new);
        return productMapper.toDto(product);
    }

    @Transactional
    public void saveProduct(ProductDto productDto) {
        BigDecimal price = productDto.getPrice();
        price.setScale(2);
        Product product = productMapper.toEntity(productDto);
        productRepository.save(product);
    }
    //    id: UUID
//    name: String
//    description: String
//    categoryId: UUID (foreign key on category)
//    price: BigDecimal
//    status: ACTIVE | DISABLED
//    createdAt: Instant
//
    @Transactional
    public void updateProduct(UUID id, ProductDto productDto) {
        Optional<Product> optional = productRepository.findById(id);
        Product product =  optional.orElseThrow(EntityNotFoundException::new);
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setProductStatus(productDto.getProductStatus());
        product.setCreatedAt(productDto.getCreatedAt());
        product.setCategory(productMapper.toEntity(productDto).getCategory());
    }

    @Transactional
        public void updateStatusProduct(UUID id){
            Product product = productRepository.findById(id).orElseThrow(EntityNotFoundException::new);
            if (product.getProductStatus() == ProductStatus.ACTIVE){
                product.setProductStatus(ProductStatus.DISABLED);
            } else {
                product.setProductStatus(ProductStatus.ACTIVE);
            }
        }

    @Transactional
    public void updatePrice(UUID id, BigDecimal price) {
        Optional<Product> optional = productRepository.findById(id);
        Product product =  optional.orElseThrow(EntityNotFoundException::new);
        product.setPrice(price);
    }

    @Transactional
    public void deleteProduct(UUID id) {
        productRepository.deleteById(id);
        log.info("удалили product по id = {}", id);
    }

    @Transactional
    public List<SupplierDto> getListSuplierProduct(UUID idProduct){
        Product product =   productRepository.findById(idProduct)
                .orElseThrow(EntityNotFoundException::new);
        return product.getListSupplier().stream()
                .map(supplierMapper::toDto)
                .toList();
    }

    @Transactional
    public void addSupplierToProduct(UUID idProduct, ProductSupplierDto productSupplierDto){
        ProductSupplier productSupplier = new ProductSupplier();
        productSupplier.setProductId(idProduct);
        productSupplier.setSupplierPrice(productSupplierDto.getSupplierPrice());
        productSupplier.setSupplierId(productSupplierDto.getSupplierId());
        productSupplier.setLeadTimeDays(productSupplierDto.getLeadTimeDays());
        productSupplierRepository.save(productSupplier);
    }

//    @Transactional
//    public List<ProductDto> getListProduct (Integer page, Integer size, String sort,
//                                            Integer minPrice, Integer maxPrice, UUID categoryId, Boolean available) {
//        return new ArrayList<>();
//    }
//

}
