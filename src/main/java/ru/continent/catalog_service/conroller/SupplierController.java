package ru.continent.catalog_service.conroller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.continent.catalog_service.mapper.SupplierMapper;
import ru.continent.catalog_service.model.dto.SupplierDto;
import ru.continent.catalog_service.service.SupplierService;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/suppliers")
public class SupplierController {

    private final SupplierService supplierService;
    private final SupplierMapper supplierMapper;

//    POST /suppliers — создание поставщика
//    GET /suppliers — список поставщиков
//    GET /suppliers/{id} — получение поставщика по id
//    POST /products/{id}/suppliers — привязка поставщика к товару
//    GET /products/{id}/suppliers — список поставщиков товара

    @PostMapping()
    public void saveSupplier(@RequestBody @Valid SupplierDto supplierDto){
        supplierService.saveSupplier(supplierDto);
    }

    @GetMapping("/{id}")
    public SupplierDto getSupplier(@PathVariable UUID id){
       return supplierService.getSupplier(id);
    }

    @GetMapping()
    public List<SupplierDto> getListSupplier(){
        return supplierService.getListSupplier();
    }

}
