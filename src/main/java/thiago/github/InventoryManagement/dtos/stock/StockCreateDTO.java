package thiago.github.InventoryManagement.dtos.stock;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class StockCreateDTO {

    private Long materialId;
    private BigDecimal quantity;
}
