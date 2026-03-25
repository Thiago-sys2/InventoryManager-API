package thiago.github.InventoryManagement.dtos.structureProductionItem;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class StructureProductionItemResponseDTO {

    private Long id;
    private Long materialId;
    private String materialName;
    private BigDecimal quantity;
}
