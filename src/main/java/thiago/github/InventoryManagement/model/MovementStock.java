package thiago.github.InventoryManagement.model;

import jakarta.persistence.*;
import lombok.Data;
import thiago.github.InventoryManagement.model.enums.MovementType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movementStock")
@Data
public class MovementStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private MovementType type;

    @Column(name = "quantity", nullable = false)
    private BigDecimal quantity;

    @Column(name = "reason")
    private String reason;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "stock_id", nullable = false)
    private Stock stock;
}
