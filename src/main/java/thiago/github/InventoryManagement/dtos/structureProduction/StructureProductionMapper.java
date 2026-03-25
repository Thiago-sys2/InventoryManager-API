package thiago.github.InventoryManagement.dtos.structureProduction;

import org.springframework.stereotype.Component;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemResponseDTO;
import thiago.github.InventoryManagement.model.Product;
import thiago.github.InventoryManagement.model.StructureProduction;

@Component
public class StructureProductionMapper {

    public StructureProduction toEntity(StructureProductionRequestDTO dto, Product product) {
        StructureProduction structure = new StructureProduction();
        structure.setProduct(product);

        return structure;
    }

    public StructureProductionResponseDTO toDTO(StructureProduction structureProduction) {
        StructureProductionResponseDTO dto = new StructureProductionResponseDTO();
        dto.setId(structureProduction.getId());
        dto.setProductId(structureProduction.getProduct().getId());
        dto.setCreatedAt(structureProduction.getCreatedAt());
        dto.setItem(
                structureProduction.getItems()
                        .stream()
                        .map(item -> {
                            StructureProductionItemResponseDTO itemDTO =
                                    new StructureProductionItemResponseDTO();
                            itemDTO.setId(item.getId());
                            itemDTO.setMaterialId(item.getMaterial().getId());
                            itemDTO.setMaterialName(item.getMaterial().getName());
                            itemDTO.setQuantity(item.getQuantity());

                            return itemDTO;
                        })
                        .toList()
        );

        return dto;
    }
}
