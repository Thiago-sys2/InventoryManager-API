package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.material.MaterialCreateDTO;
import thiago.github.InventoryManagement.dtos.material.MaterialResponseDTO;
import thiago.github.InventoryManagement.dtos.material.MaterialStatusDTO;
import thiago.github.InventoryManagement.dtos.material.MaterialUpdateDTO;
import thiago.github.InventoryManagement.service.MaterialService;

import java.util.List;

@RestController
@RequestMapping("/api/material")
@AllArgsConstructor
public class MaterialController {

    private final MaterialService materialService;

    @Operation(
            summary = "Create a material",
            description = "Endpoint responsible for creating a material in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully created."),
            @ApiResponse(responseCode = "400", description = "Invalid data."),
            @ApiResponse(responseCode = "400", description = "This name already exists in the system."),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "409", description = "The name cannot be left blank."),
            @ApiResponse(responseCode = "500", description = "Error invalid.")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public MaterialResponseDTO createMaterial(@RequestBody MaterialCreateDTO dto) {
        return materialService.createMaterial(dto);
    }

    @Operation(
            summary = "Update a material",
            description = "Endpoint responsible for updating material in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Update completed successfully."),
            @ApiResponse(responseCode = "400", description = "Invalid data."),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "404", description = "Material not found."),
            @ApiResponse(responseCode = "409", description = "It is not possible to update material that is inactive."),
            @ApiResponse(responseCode = "500", description = "Internal error.")
    })
    @PutMapping("/{materialId}")
    @PreAuthorize("hasRole('ADMIN')")
    public MaterialResponseDTO updateMaterial(
            @PathVariable Long materialId,
            @RequestBody MaterialUpdateDTO dto) {

        return materialService.updateMaterial(materialId, dto);
    }

    @Operation(
            summary = "Search for all materials in the system.",
            description = "Endpoint responsible for retrieving all materials from the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Search completed successfully."),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Internal error."),
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<MaterialResponseDTO> findAllMaterials() {
        return materialService.findAllMaterials();
    }

    @Operation(
            summary = "Search for a specific material in the system.",
            description = "Endpoint responsible for searching for a material by its ID in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Search completed successfully."),
            @ApiResponse(responseCode = "400", description = "Invalid data."),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Material not found."),
            @ApiResponse(responseCode = "500", description = "Internal error.")
    })
    @GetMapping("/{materialId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public MaterialResponseDTO findByIdMaterial(@PathVariable Long materialId) {
        return materialService.findByIdMaterial(materialId);
    }

    @Operation(
            summary = "Deletes a material",
            description = "Endpoint responsible for deleting material from the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully deleted."),
            @ApiResponse(responseCode = "400", description = "Invalid data."),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "404", description = "Material not found."),
            @ApiResponse(responseCode = "500", description = "Internal error.")
    })
    @DeleteMapping("/{materialId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteMaterial(@PathVariable Long materialId) {
        materialService.deleteMaterial(materialId);
    }

    @Operation(
            summary = "Change the material status",
            description = "Endpoint responsible for changing the material status from ACTIVE to INACTIVE in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status change successfully completed."),
            @ApiResponse(responseCode = "400", description = "Invalid data."),
            @ApiResponse(responseCode = "403", description = "Access denied"),
            @ApiResponse(responseCode = "404", description = "Material not found."),
            @ApiResponse(responseCode = "500", description = "Internal error.")
    })
    @PutMapping("/change-status/{materialId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void changeStatus(
            @PathVariable Long materialId,
            @RequestBody MaterialStatusDTO dto) {

        materialService.changeStatus(materialId, dto);
    }
}
