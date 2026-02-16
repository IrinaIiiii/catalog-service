package ru.continent.catalog_service.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;


//id: UUID
//name: String (NotBlank, unique)
//parent: Category (nullable, self-relation for tree

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "categories")
@Builder
public class Category {

    private UUID id;
    private String name;
    private Category parent;

}
