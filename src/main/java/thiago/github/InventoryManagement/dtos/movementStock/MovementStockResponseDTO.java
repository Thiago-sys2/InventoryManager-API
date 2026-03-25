package thiago.github.InventoryManagement.dtos.movementStock;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.MovementType;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class MovementStockResponseDTO {

    private Long id;
    private MovementType type;
    private BigDecimal quantity;
    private String reason;
}
