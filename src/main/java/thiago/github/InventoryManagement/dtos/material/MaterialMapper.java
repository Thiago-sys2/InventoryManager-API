package thiago.github.InventoryManagement.dtos.material;

import org.springframework.stereotype.Component;
import thiago.github.InventoryManagement.model.Material;

@Component
public class MaterialMapper {

    public MaterialResponseDTO toDTO(Material material) {
        MaterialResponseDTO dto = new MaterialResponseDTO();
        dto.setId(material.getId());
        dto.setName(material.getName());
        dto.setDescription(material.getDescription());
        dto.setUnit(material.getUnit());
        dto.setStatus(material.getStatus());
        dto.setMinimumQuantity(material.getMinimumQuantity());

        return dto;
    }

    public Material toEntity(MaterialCreateDTO dto) {
        Material material = new Material();
        material.setName(dto.getName());
        material.setDescription(dto.getDescription());
        material.setUnit(dto.getUnit());
        material.setMinimumQuantity(dto.getMinimumQuantity());

        return material;
    }
}
