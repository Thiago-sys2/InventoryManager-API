package thiago.github.InventoryManagement.dtos.auth;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;
}
