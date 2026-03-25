package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.aspectj.lang.annotation.DeclareError;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.product.ProductCreateDTO;
import thiago.github.InventoryManagement.dtos.product.ProductResponseDTO;
import thiago.github.InventoryManagement.dtos.product.ProductStatusDTO;
import thiago.github.InventoryManagement.dtos.product.ProductUpdateDTO;
import thiago.github.InventoryManagement.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @Operation(
            summary = "Create product",
            description = "Endpoint responsible for creating a product in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Product created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "409", description = "Product already exists"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponseDTO createProduct(@RequestBody ProductCreateDTO dto) {
        return productService.createProduct(dto);
    }

    @Operation(
            summary = "Update product",
            description = "Endpoint responsible for updating a product in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product updated successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "409", description = "Conflict updating product"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PutMapping("{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponseDTO updateProduct(
            @PathVariable Long productId,
            @RequestBody ProductUpdateDTO dto) {
        return productService.updateProduct(productId, dto);
    }

    @Operation(
            summary = "List all products",
            description = "Endpoint responsible for listing all products in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Products retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<ProductResponseDTO> findAll() {
        return productService.findAllProducts();
    }

    @Operation(
            summary = "Find product by ID",
            description = "Endpoint responsible for listing a product by its ID in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product found"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @GetMapping("{productId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ProductResponseDTO findByIdProduct(@PathVariable Long productId) {
        return productService.findByIdProduct(productId);
    }

    @Operation(
            summary = "Delete product",
            description = "Endpoint responsible for deleting a product from the system by its ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @DeleteMapping("{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
    }

    @Operation(
            summary = "Changes the product status.",
            description = "Endpoint responsible for changing the product's status, such as ACTIVE or INACTIVE in the system."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status updated successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied."),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "500", description = "Error Internal")
    })
    @PutMapping("/change-status/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void changeStatus(
            @PathVariable Long productId,
            @RequestBody ProductStatusDTO dto) {

        productService.changeStatus(dto, productId);
    }
}
