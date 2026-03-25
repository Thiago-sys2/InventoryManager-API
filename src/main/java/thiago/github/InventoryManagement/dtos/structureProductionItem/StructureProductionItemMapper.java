package thiago.github.InventoryManagement.dtos.structureProductionItem;

import org.springframework.stereotype.Component;
import thiago.github.InventoryManagement.model.StructureProductionItem;

@Component
public class StructureProductionItemMapper {

    public StructureProductionItemResponseDTO toDTO(StructureProductionItem item) {
        StructureProductionItemResponseDTO dto = new StructureProductionItemResponseDTO();
        dto.setId(item.getId());
        dto.setQuantity(item.getQuantity());
        dto.setMaterialId(item.getMaterial().getId());
        dto.setMaterialName(item.getMaterial().getName());

        return dto;
    }

    public StructureProductionItem toEntity(StructureProductionItemCreateDTO dto) {
        StructureProductionItem item = new StructureProductionItem();
        item.setQuantity(dto.getQuantity());

        return item;
    }
}
