package thiago.github.InventoryManagement.dtos.product;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.Status;

@Data
@NoArgsConstructor
public class ProductStatusDTO {

    private Status status;
}
