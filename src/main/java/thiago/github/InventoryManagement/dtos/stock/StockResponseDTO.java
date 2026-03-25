package thiago.github.InventoryManagement.dtos.stock;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class StockResponseDTO {

    private Long id;
    private Long materialId;
    private BigDecimal quantity;
}
