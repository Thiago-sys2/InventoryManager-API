package thiago.github.InventoryManagement.dtos.product;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductCreateDTO {

    private String name;
    private Double price;
    private String description;
}
