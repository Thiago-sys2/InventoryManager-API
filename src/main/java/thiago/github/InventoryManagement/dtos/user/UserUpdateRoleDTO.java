package thiago.github.InventoryManagement.dtos.user;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import thiago.github.InventoryManagement.model.enums.Role;

@Getter
@Setter
public class UserUpdateRoleDTO {

    @NotNull
    private Role role;
}
