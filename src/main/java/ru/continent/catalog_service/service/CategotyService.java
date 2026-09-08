package ru.continent.catalog_service.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.catalog_service.mapper.CategoryMapper;
import ru.continent.catalog_service.model.dto.CategoryDto;
import ru.continent.catalog_service.model.dto.TreeCategoriesDto;
import ru.continent.catalog_service.model.entity.Category;
import ru.continent.catalog_service.repository.CategoryRepository;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategotyService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Transactional
    public CategoryDto getCategory(UUID id){
        Optional<Category> optional = categoryRepository.findById(id);
        Category category = optional.orElseThrow(EntityNotFoundException::new);
        return categoryMapper.toDto(category);
    }


    @Transactional
    public void saveCategory(CategoryDto categoryDto) {
        Category category = categoryMapper.toEntity(categoryDto);
        categoryRepository.save(category);
    }

    @Transactional
    public List<TreeCategoriesDto> getTreeCategories() {
        List<TreeCategoriesDto> treeCategoriesDtoList = new ArrayList<>();
        List<Category> listNotParents = new ArrayList<>();
        List<Category> listAllCategory = categoryRepository.findAll();
        Map<UUID, List<Category>> mapOneParent = new HashMap<>();
        for (Category category : listAllCategory) {
            List<Category> listDautcher = new ArrayList<>();
            if (category.getParent() != null) {
                if (mapOneParent.containsKey(category.getParent().getId())) {
                    mapOneParent.get(category.getParent().getId()).add(category);
                } else {
                    listDautcher.add(category);
                    mapOneParent.put(category.getParent().getId(), listDautcher);
                }
            }
        }

        for (Category category : listAllCategory) {
            if (category.getParent() == null) {
                listNotParents.add(category);
            }
        }

        for (Category category : listNotParents) {
            treeCategoriesDtoList.add(getDautcherCategory(category, mapOneParent));
        }

        return treeCategoriesDtoList;

    }

    private TreeCategoriesDto getDautcherCategory(Category category, Map<UUID,List<Category>> mapOneParent){
//        List<Category> listDautcher = mapOneParent.get(category.getId());
        List<Category> listDautcher = mapOneParent.getOrDefault(category.getId(),  new ArrayList<>());

            List<TreeCategoriesDto> listDautcherDautchers = listDautcher.stream()
                    .map(child -> getDautcherCategory(child, mapOneParent))
                    .toList();

            return TreeCategoriesDto.builder()
                    .id(category.getId())
                    .name(category.getName())
                    .listDaughterCategories(listDautcherDautchers)
                    .build();

    }

}
