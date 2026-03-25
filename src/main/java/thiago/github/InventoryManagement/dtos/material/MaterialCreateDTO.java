package thiago.github.InventoryManagement.dtos.material;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import thiago.github.InventoryManagement.model.enums.MaterialUnit;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class MaterialCreateDTO {

    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private MaterialUnit unit;

    @NotBlank
    private BigDecimal minimumQuantity;
}
