package ru.continent.catalog_service.conroller;


import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.continent.catalog_service.model.dto.ProductDto;
import ru.continent.catalog_service.model.dto.ProductSupplierDto;
import ru.continent.catalog_service.model.dto.SupplierDto;
import ru.continent.catalog_service.model.entity.ProductSupplier;
import ru.continent.catalog_service.service.ProductService;
import ru.continent.catalog_service.service.ProductSupplierService;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {


//    POST /products — создание нового товара в системе
//    GET /products/{id} — получение товара по id
//    GET /products — поиск и фильтрация товаров
//    PUT /products/{id} — полное обновление товара
//    PATCH /products/{id}/status — изменение статуса товара (активен/отключен)

//    POST /products/{id}/suppliers — привязка поставщика к товару
//    GET /products/{id}/suppliers — список поставщиков товара

    private final ProductService productService;
    private final ProductSupplierService productSupplierService;


    @GetMapping("/{id}/suppliers")
    public List<SupplierDto> getListSuplierProduct(@PathVariable UUID id){
        return productService.getListSuplierProduct(id);
    }

    @GetMapping("/{id}")
    public ProductDto getProduct (@PathVariable UUID id) {
        return  productService.getProduct(id);
    }

    @PostMapping()
    public void saveProduct(@RequestBody @Valid ProductDto productDto){
            productService.saveProduct(productDto);
    }

    @PutMapping("/{id}")
    public void updateProduct(@PathVariable UUID id, @RequestBody @Valid ProductDto productDto){
        productService.updateProduct(id, productDto);
    }

    @PatchMapping("/{id}/status")
    public void updateStatusProduct(@PathVariable UUID id){
        productService.updateStatusProduct(id);
    }

     @PatchMapping("/{id}")
    public void updatePrice(@PathVariable UUID id,  @RequestParam BigDecimal price){
        productService.updatePrice(id,price);
    }


    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable UUID id) {
        productService.deleteProduct(id);
    }
//    POST /products/{id}/suppliers — привязка поставщика к товару

    @PostMapping("/{id}/suppliers")
    public void addSuppliertoProduct(@PathVariable UUID id,  @RequestBody @Valid ProductSupplierDto productSupplierDto){
        log.info("пришел запрос на привязку поставщика к товару по IdТовара = {}, productSupplierDto = {}", id,  productSupplierDto);
        productService.addSupplierToProduct(id, productSupplierDto);
//        log.info("обновили comment по id = {}, comment = {}", id, comment);
    }

//    @GetMapping()
//    public List<ProductDto> getListProduct(){
//        productService.getListProduct();
//    }

}
