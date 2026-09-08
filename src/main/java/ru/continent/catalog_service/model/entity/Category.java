package ru.continent.catalog_service.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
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

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable=false, unique=true)
    private String name;


    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category parent;

    @OneToMany(mappedBy = "parent",  cascade = {CascadeType.ALL})
    private List<Category> listDaughterCategories;



}
