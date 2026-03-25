package thiago.github.InventoryManagement.dtos.structureProduction;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemResponseDTO;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class StructureProductionResponseDTO {

    private Long id;
    private Long productId;
    private List<StructureProductionItemResponseDTO> item;
    private LocalDateTime createdAt;
}
