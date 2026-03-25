package thiago.github.InventoryManagement.dtos.structureProductionItem;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class StructureProductionItemCreateDTO {

    private Long structureProductionId;
    private Long materialId;
    private BigDecimal quantity;
}
