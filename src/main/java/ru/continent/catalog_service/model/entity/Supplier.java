package ru.continent.catalog_service.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.scheduling.config.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "suppliers")
@Builder
public class Supplier {
//
//    id: UUID
//    name: String
//    email: String
//    phone: String

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable=false, unique=true)
    private String name;

    @Column(name = "email", nullable=false)
    private String email;

    @Column(name = "phone", nullable=false)
    private String phone ;

    @ManyToMany(mappedBy ="listSupplier",  cascade = {CascadeType.ALL})
    private List<Product> listProducts = new ArrayList<>();
}
