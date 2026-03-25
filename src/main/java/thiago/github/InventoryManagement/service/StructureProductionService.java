package thiago.github.InventoryManagement.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.structureProduction.StructureProductionMapper;
import thiago.github.InventoryManagement.dtos.structureProduction.StructureProductionRequestDTO;
import thiago.github.InventoryManagement.dtos.structureProduction.StructureProductionResponseDTO;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.Product;
import thiago.github.InventoryManagement.model.StructureProduction;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.repository.ProductRepository;
import thiago.github.InventoryManagement.repository.StructureProductionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class StructureProductionService {

    private final StructureProductionRepository structureProductionRepository;
    private final StructureProductionMapper structureProductionMapper;
    private final ProductRepository productRepository;

    public StructureProductionResponseDTO createStructure(StructureProductionRequestDTO dto) {
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));

        if (product.getStatus() == Status.INACTIVE) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "Creating a production structure for an inactive product is not allowed."
            );
        }

        if (structureProductionRepository.existsByProductId(dto.getProductId())) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "This product already has a BOM."
            );
        }

        StructureProduction structureProduction = structureProductionMapper.toEntity(dto, product);
        structureProduction.setCreatedAt(LocalDateTime.now());

        structureProduction = structureProductionRepository.save(structureProduction);

        return structureProductionMapper.toDTO(structureProduction);
    }

    public List<StructureProductionResponseDTO> findAllStructure() {
        return structureProductionRepository.findAll()
                .stream()
                .map(structureProductionMapper::toDTO)
                .toList();
    }

    public StructureProductionResponseDTO findByStructureId(Long structureId) {
        StructureProduction structure =
                structureProductionRepository.findByIdWithItems(structureId)
                        .orElseThrow(() -> new ApiExceptions(
                                HttpStatus.NOT_FOUND,
                                "Structure Production not found."
                        ));

        return structureProductionMapper.toDTO(structure);
    }

    @Transactional
    public void deleteStructure(Long structureId) {
        StructureProduction structure = structureProductionRepository.findById(structureId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Structure Production not found."
                ));

        Product product = structure.getProduct();

        if (product != null) {
            product.setStructureProduction(null);
        }

        structureProductionRepository.delete(structure);
    }
}
