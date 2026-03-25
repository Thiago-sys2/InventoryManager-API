package thiago.github.InventoryManagement.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.material.*;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.Material;
import thiago.github.InventoryManagement.model.Stock;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.repository.MaterialRepository;
import thiago.github.InventoryManagement.repository.StockRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;
    private final StockRepository stockRepository;
    private final MaterialMapper materialMapper;

    @Transactional
    public MaterialResponseDTO createMaterial(MaterialCreateDTO dto) {

        if (dto == null) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Request body cannot null.");
        }

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "The material name cannot be null or blank."
                    );
        }

        if (materialRepository.existsByName(dto.getName())) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "A material with that name already exists."
            );
        }


        Material material = materialMapper.toEntity(dto);

        material.setCreatedAt(LocalDateTime.now());
        material.setStatus(Status.ACTIVE);

        material = materialRepository.save(material);

        Stock stock = new Stock();
        stock.setMaterial(material);
        stock.setQuantity(BigDecimal.ZERO);

        stockRepository.save(stock);

        return materialMapper.toDTO(material);
    }

    public MaterialResponseDTO updateMaterial(Long materialId, MaterialUpdateDTO dto) {

        if (dto == null) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Request body cannot be null."
            );
        }

        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Material not found."
                        ));

        if (material.getStatus() == Status.INACTIVE)  {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "Updating deactivated material is not allowed."
            );
        }

        if (dto.getName() != null && !dto.getName().isBlank()) {
            material.setName(dto.getName());
        }
        if (dto.getDescription() != null && !dto.getDescription().isBlank()) {
            material.setDescription(dto.getDescription());
        }
        if (dto.getMinimumQuantity() != null) {
            if (dto.getMinimumQuantity().compareTo(BigDecimal.ZERO) < 0) {
                throw new ApiExceptions(
                        HttpStatus.BAD_REQUEST,
                        "Minimum quantity cannot be negative."
                );
            }
            material.setMinimumQuantity(dto.getMinimumQuantity());
        }
        if (dto.getUnit() != null) {
            material.setUnit(dto.getUnit());
        }

        material.setUpdatedAt(LocalDateTime.now());

        Material updateMaterial = materialRepository.save(material);

        return materialMapper.toDTO(updateMaterial);
    }

    public List<MaterialResponseDTO> findAllMaterials() {
        return materialRepository.findAll()
                .stream()
                .map(materialMapper::toDTO)
                .toList();
    }

    public MaterialResponseDTO findByIdMaterial(Long materialId) {

        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Material not found."
                ));

        return materialMapper.toDTO(material);
    }

    public void deleteMaterial(Long materialId) {

        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Material not found."
                ));

        materialRepository.delete(material);
    }

    public void changeStatus(Long materialId, MaterialStatusDTO dto) {

        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Material not found."
                ));

        if (material.getStatus() == dto.getStatus()) {
            return;
        }

        material.setStatus(dto.getStatus());

        materialRepository.save(material);
    }
}
