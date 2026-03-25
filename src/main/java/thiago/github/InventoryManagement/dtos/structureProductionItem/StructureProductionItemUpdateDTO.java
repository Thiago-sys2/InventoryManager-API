package thiago.github.InventoryManagement.dtos.structureProductionItem;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class StructureProductionItemUpdateDTO {

    private BigDecimal quantity;
}
