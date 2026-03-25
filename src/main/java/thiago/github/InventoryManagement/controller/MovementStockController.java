package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.movementStock.MovementStockCreateDTO;
import thiago.github.InventoryManagement.dtos.movementStock.MovementStockResponseDTO;
import thiago.github.InventoryManagement.service.MovementStockService;

import java.util.List;

@RestController
@RequestMapping("/api/movement-stock")
@AllArgsConstructor
public class MovementStockController {

    private final MovementStockService movementStockService;

    @Operation(
            summary = "Creates a stock movement",
            description = "Endpoint responsible for creating a stock movement."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully created."),
            @ApiResponse(responseCode = "400", description = "Quantity cannot be negative."),
            @ApiResponse(responseCode = "400", description = "The type cannot be null."),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Stock nof found."),
            @ApiResponse(responseCode = "500", description = "Error internal,")
    })
    @PostMapping("/{stockId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public MovementStockResponseDTO createMovementStock(
            @PathVariable Long stockId,
            @RequestBody MovementStockCreateDTO dto
    ) {
        return movementStockService.createMovementStock(stockId, dto);
    }

    @Operation(
            summary = "Search for all stock movements.",
            description = "Endpoint responsible for retrieving all stock movements."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status change successfully completed."),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<MovementStockResponseDTO> findAllMovements() {
        return movementStockService.findAllMovements();
    }

    @Operation(
            summary = "Search for a stock movement by ID.",
            description = "Endpoint responsible for retrieving a stock movement by ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Search completed successfully"),
            @ApiResponse(responseCode = "404", description = "Movement not found."),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error Internal.")
    })
    @GetMapping("/{movementStockId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public MovementStockResponseDTO findByIdMovementStock(Long movementStockId) {
        return movementStockService.findByIdMovements(movementStockId);
    }
}
