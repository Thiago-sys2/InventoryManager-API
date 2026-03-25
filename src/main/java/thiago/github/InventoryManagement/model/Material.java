package thiago.github.InventoryManagement.model;

import jakarta.persistence.*;
import lombok.Data;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.model.enums.MaterialUnit;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "materials")
@Data
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit", nullable = false)
    private MaterialUnit unit;

    @Column(name = "minimumQuantity", nullable = false)
    private BigDecimal minimumQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

    @OneToOne(mappedBy = "material", cascade = CascadeType.ALL, orphanRemoval = true)
    private Stock stock;

    @OneToMany(mappedBy = "material")
    private List<StructureProductionItem> struckItem = new ArrayList<>();
}
