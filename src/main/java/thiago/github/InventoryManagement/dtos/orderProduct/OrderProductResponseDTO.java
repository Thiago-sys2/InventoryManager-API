package thiago.github.InventoryManagement.dtos.orderProduct;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.StatusProduction;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class OrderProductResponseDTO {

    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    private StatusProduction status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
