package thiago.github.InventoryManagement.model;

import jakarta.persistence.*;
import lombok.Data;
import thiago.github.InventoryManagement.model.enums.Status;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "product")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "price")
    private Double price;

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    private Status status;

    @Column(name = "createdAt", length = 500)
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updateAt;

    @OneToOne(mappedBy = "product")
    private StructureProduction structureProduction;

    @OneToMany(mappedBy = "product")
    private List<OrderProduction> orderProductions = new ArrayList<>();
}
