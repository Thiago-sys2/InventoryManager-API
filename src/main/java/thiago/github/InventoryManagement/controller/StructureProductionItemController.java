package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemCreateDTO;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemResponseDTO;
import thiago.github.InventoryManagement.dtos.structureProductionItem.StructureProductionItemUpdateDTO;
import thiago.github.InventoryManagement.service.StructureProductionItemService;

import java.util.List;

@RestController
@RequestMapping("/api/structure-production-item")
@AllArgsConstructor
public class StructureProductionItemController {

    private final StructureProductionItemService service;

    @Operation(
            summary = "Add item to production structure (BOM)",
            description = "Endpoint responsible for creating an item in the production structure of the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Item created successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Structure or material not found"),
            @ApiResponse(responseCode = "400", description = "Invalid quantity"),
            @ApiResponse(responseCode = "409", description = "Material inactive"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public StructureProductionItemResponseDTO createStructureItem(@RequestBody StructureProductionItemCreateDTO dto) {
        return service.createStructureItem(dto);
    }

    @Operation(
            summary = "Update structure item quantity",
            description = "Endpoint responsible for updating an item in a production structure using its ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Item updated successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Item not found"),
            @ApiResponse(responseCode = "400", description = "Invalid quantity"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @PutMapping("/{structureItemId}")
    @PreAuthorize("hasRole('ADMIN')")
    public StructureProductionItemResponseDTO updateStructureItem(@PathVariable Long structureItemId,
                                                                  @RequestBody StructureProductionItemUpdateDTO dto) {
        return service.updateStructureItem(structureItemId, dto);
    }

    @Operation(
            summary = "List all structure items",
            description = "Endpoint responsible for listing all production structure items in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Items retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<StructureProductionItemResponseDTO> findAllStructureItemItem() {
        return service.findAllStructureItem();
    }

    @Operation(
            summary = "Find structure item by ID",
            description = "Endpoint responsible for listing a specific production structure item by its ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Item found"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Item not found"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @GetMapping("/{structureItemId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public StructureProductionItemResponseDTO findByStructureItem(@PathVariable Long structureItemId) {
        return service.findByStructureItem(structureItemId);
    }

    @Operation(
            summary = "Delete structure item",
            description = "Endpoint responsible for deleting a specific production item by its ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Item deleted successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Item not found"),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @DeleteMapping("/{structureItemId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteStructureItem(@PathVariable Long structureItemId) {
        service.deleteStructureItem(structureItemId);
    }

}
