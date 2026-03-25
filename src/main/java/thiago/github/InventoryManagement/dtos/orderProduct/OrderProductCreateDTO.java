package thiago.github.InventoryManagement.dtos.orderProduct;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderProductCreateDTO {

    private Integer quantity;
    private Long productId; //excluir
}
