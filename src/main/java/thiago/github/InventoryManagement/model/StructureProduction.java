package thiago.github.InventoryManagement.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "structureProduction")
@Getter
@Setter
public class StructureProduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    @OneToOne
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;

    @OneToMany(mappedBy = "structureProduction", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StructureProductionItem> items = new ArrayList<>();
}
