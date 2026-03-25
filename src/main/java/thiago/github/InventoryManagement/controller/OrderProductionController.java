package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.orderProduct.OrderProductCreateDTO;
import thiago.github.InventoryManagement.dtos.orderProduct.OrderProductResponseDTO;
import thiago.github.InventoryManagement.service.OrderProductionService;

import java.util.List;

@RestController
@RequestMapping("/api/order-product")
@AllArgsConstructor
public class OrderProductionController {

    private final OrderProductionService orderProductionService;

    @Operation(
            summary = "Create production order",
            description = "Endpoint responsible for creating a production order in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Order created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PostMapping("/{productId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public OrderProductResponseDTO createOrder(@PathVariable Long productId,
                                          @RequestBody OrderProductCreateDTO dto) {

        return orderProductionService.createOrder(productId, dto);
    }

    @Operation(
            summary = "Update production order",
            description = "Endpoint responsible for updating a production order in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Order updated successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "409", description = "Order already in production"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PutMapping("/{orderId}")
    @PreAuthorize("hasRole('ADMIN')")
    public OrderProductResponseDTO update(@PathVariable Long orderId) {
        return orderProductionService.updateOrder(orderId);
    }

    @Operation(
            summary = "Find order by ID",
            description = "Endpoint responsible for retrieving a production order from the system by ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Order found"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Error Internal")

    })
    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public OrderProductResponseDTO findByIdOrder(@PathVariable Long orderId) {
        return orderProductionService.findByIdOrder(orderId);
    }

    @Operation(
            summary = "Search all production orders.",
            description = "Endpoint responsible for retrieving all production orders from the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Orders retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<OrderProductResponseDTO> findAllOrders() {
        return orderProductionService.findAllOrders();
    }

    @Operation(
            summary = "Initiate a production order.",
            description = "Endpoint responsible for initiating a production order in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Order started successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "409", description = "Invalid order status"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PatchMapping("/start-order/{orderId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public void startOrder(@PathVariable Long orderId) {
        orderProductionService.startOrder(orderId);
    }

    @Operation(
            summary = "Finalizes a production order.",
            description = "Endpoint responsible for finalizing a production order in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Order finished successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "409", description = "Order not started"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PatchMapping("/finish-order/{orderId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public void finishOrder(@PathVariable Long orderId) {
        orderProductionService.finishOrder(orderId);
    }

    @Operation(
            summary = "Cancel a production order.",
            description = "Endpoint responsible for canceling a production order in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Order canceled successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "409", description = "Order already completed or canceled"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PatchMapping("/cancel-order/{orderId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void cancelOrder(@PathVariable Long orderId) {
        orderProductionService.cancelOrder(orderId);
    }
}
