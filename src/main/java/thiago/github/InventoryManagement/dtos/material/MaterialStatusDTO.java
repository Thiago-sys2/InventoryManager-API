package thiago.github.InventoryManagement.dtos.material;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.Status;

@Data
@NoArgsConstructor
public class MaterialStatusDTO {

    private Status status;
}
