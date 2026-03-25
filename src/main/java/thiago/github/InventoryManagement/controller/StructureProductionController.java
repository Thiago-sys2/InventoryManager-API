package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.structureProduction.StructureProductionRequestDTO;
import thiago.github.InventoryManagement.dtos.structureProduction.StructureProductionResponseDTO;
import thiago.github.InventoryManagement.service.StructureProductionService;

import java.util.List;

@RestController
@RequestMapping("/api/structure-production")
@AllArgsConstructor
public class StructureProductionController {

    private final StructureProductionService structureProductionService;

    @Operation(
            summary = "Create production structure (BOM)",
            description = "Endpoint responsible for creating a structure (BOM) in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Structure created successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "409", description = "Structure already exists or product inactive"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public StructureProductionResponseDTO createStructure(@RequestBody StructureProductionRequestDTO dto) {
        return structureProductionService.createStructure(dto);
    }

    @Operation(
            summary = "List all production structures",
            description = "Endpoint responsible for retrieving all production structures of the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Structures retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<StructureProductionResponseDTO> findAllStructure() {
        return structureProductionService.findAllStructure();
    }

    @Operation(
            summary = "Find structure by ID with items",
            description = "Endpoint responsible for searching for a production structure by its ID in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Structure found"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Structure not found"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @GetMapping("/{structureId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public StructureProductionResponseDTO findByStructureId(@PathVariable Long structureId) {
        return structureProductionService.findByStructureId(structureId);
    }

    @Operation(
            summary = "Delete production structure",
            description = "Endpoint responsible for deleting a production structure by its ID in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Structure deleted successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Structure not found"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @DeleteMapping("/{structureId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteStructure(@PathVariable Long structureId) {
        structureProductionService.deleteStructure(structureId);
    }
}
