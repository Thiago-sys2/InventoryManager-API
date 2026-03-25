package thiago.github.InventoryManagement.dtos.auth;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String username;
    private String password;
}
