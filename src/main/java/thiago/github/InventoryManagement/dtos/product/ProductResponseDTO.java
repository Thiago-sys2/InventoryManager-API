package thiago.github.InventoryManagement.dtos.product;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.Status;

@Data
@NoArgsConstructor
public class ProductResponseDTO {

    private Long id;
    private String name;
    private Double price;
    private String description;
    private Status status;
}
