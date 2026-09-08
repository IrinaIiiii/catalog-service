package ru.continent.catalog_service.conroller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.continent.catalog_service.model.dto.CategoryDto;
import ru.continent.catalog_service.model.dto.TreeCategoriesDto;
import ru.continent.catalog_service.service.CategotyService;

import java.util.List;
import java.util.UUID;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategotyService categotyService;


    @GetMapping("/{id}")
    public CategoryDto getCommentDto(@PathVariable UUID id){
        return categotyService.getCategory(id);
    }

    @PostMapping
    public void saveCategory(@RequestBody @Valid CategoryDto categoryDto){
        log.info("пришёл запрос на создание category = {}", categoryDto);
        categotyService.saveCategory(categoryDto);
    }

    //GET /categories/tree — получение дерева категорий

    @GetMapping("/tree")
    public List<TreeCategoriesDto> getTreeCategories(){
        return categotyService.getTreeCategories();
    }

}
