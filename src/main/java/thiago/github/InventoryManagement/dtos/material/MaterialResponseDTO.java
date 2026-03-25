package thiago.github.InventoryManagement.dtos.material;

import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.model.enums.MaterialUnit;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class MaterialResponseDTO {

    private Long id;
    private String name;
    private String description;
    private MaterialUnit unit;
    private BigDecimal minimumQuantity;
    private Status status;
}
