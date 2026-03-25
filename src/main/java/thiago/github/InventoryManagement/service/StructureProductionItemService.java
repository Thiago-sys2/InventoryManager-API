package thiago.github.InventoryManagement.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemCreateDTO;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemResponseDTO;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemUpdateDTO;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemMapper;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.Material;
import thiago.github.InventoryManagement.model.StructureProduction;
import thiago.github.InventoryManagement.model.StructureProductionItem;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.repository.MaterialRepository;
import thiago.github.InventoryManagement.repository.StructureProductionItemRepository;
import thiago.github.InventoryManagement.repository.StructureProductionRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class StructureProductionItemService {

    private final StructureProductionItemRepository structureProductionItemRepository;
    private final StructureProductionRepository structureProductionRepository;
    private final MaterialRepository materialRepository;
    private final StructureProductionItemMapper structureProductionItemMapper;

    public StructureProductionItemResponseDTO createStructureItem(StructureProductionItemCreateDTO dto) {
        StructureProduction structureProduction = structureProductionRepository.findById(dto.getStructureProductionId())
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Structure Production not found."
                ));

        Material material = materialRepository.findById(dto.getMaterialId())
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Material not found."
                ));

        if (material.getStatus() == Status.INACTIVE) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "The material needs to be active."
            );
        }

        if (dto.getQuantity().compareTo(BigDecimal.ZERO) < 0) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Quantity cannot be negative."
            );
        }

        StructureProductionItem item = structureProductionItemMapper.toEntity(dto);

        item.setMaterial(material);

        item.setStructureProduction(structureProduction);

        item = structureProductionItemRepository.save(item);

        return structureProductionItemMapper.toDTO(item);
    }

    public StructureProductionItemResponseDTO updateStructureItem(Long structureItemId,
                                                     StructureProductionItemUpdateDTO dto) {
        StructureProductionItem item  = structureProductionItemRepository.findById(structureItemId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Structure Production Item not found."
                ));

        if (dto.getQuantity() == null || dto.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Quantity cannot be negative."
            );
        }

        item.setQuantity(dto.getQuantity());

        StructureProductionItem itemUpdate = structureProductionItemRepository.save(item);

        return structureProductionItemMapper.toDTO(itemUpdate);
    }

    public List<StructureProductionItemResponseDTO> findAllStructureItem() {
        return structureProductionItemRepository.findAll()
                .stream()
                .map(structureProductionItemMapper::toDTO)
                .toList();
    }

    public StructureProductionItemResponseDTO findByStructureItem(Long structureItemId) {
        StructureProductionItem item = structureProductionItemRepository.findById(structureItemId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Structure Production Item not found."
                ));

        return structureProductionItemMapper.toDTO(item);
    }

    public void deleteStructureItem(Long structureItemId) {
        StructureProductionItem item = structureProductionItemRepository.findById(structureItemId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Structure Production Item not found."
                ));

        structureProductionItemRepository.delete(item);
    }
}
