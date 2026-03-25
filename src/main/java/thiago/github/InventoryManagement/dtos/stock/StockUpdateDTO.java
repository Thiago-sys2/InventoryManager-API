package thiago.github.InventoryManagement.dtos.stock;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class StockUpdateDTO {

    @NotNull
    private Long materialId;
    private BigDecimal quantity;
}
