package thiago.github.InventoryManagement.model;

import jakarta.persistence.*;
import lombok.Data;
import thiago.github.InventoryManagement.model.enums.StatusProduction;

import java.time.LocalDateTime;

@Entity
@Table(name = "orderProduction")
@Data
public class OrderProduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusProduction status;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

    @Column(name = "finishedAt")
    private LocalDateTime finishedAt;

    @Column(name = "startedAt")
    private LocalDateTime startedAt;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
