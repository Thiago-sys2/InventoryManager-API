package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.stock.StockResponseDTO;
import thiago.github.InventoryManagement.service.StockService;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
@AllArgsConstructor
public class StockController {

    private final StockService stockService;

    @Operation(
            summary = "List all stocks",
            description = "Endpoint responsible for listing all stock items in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stocks retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error internal.")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<StockResponseDTO> findAllStocks() {
        return stockService.findAllStocks();
    }

    @Operation(
            summary = "Find stock by material Id.",
            description = "Endpoint responsible for listing a stock item by the ID of the material it belongs to in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock found"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Stock not found"),
            @ApiResponse(responseCode = "500", description = "Invalid stock state")
    })
    @GetMapping("/{materialId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public StockResponseDTO findByMaterialId(@PathVariable Long materialId) {
        return stockService.findByMaterialId(materialId);
    }
}
