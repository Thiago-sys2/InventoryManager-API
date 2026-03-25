package thiago.github.InventoryManagement.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import thiago.github.InventoryManagement.dtos.user.UserUpdateRoleDTO;
import thiago.github.InventoryManagement.service.UserService;

@RestController
@RequestMapping("/api/user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(
            summary = "Updates a user's role.",
            description = "Endpoint is responsible for changing a user's workload, such as changing USER to ADMIN, or vice versa."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Role updated successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "400", description = "Invalid role"),
            @ApiResponse(responseCode = "403", description = "Operation not allowed"),
            @ApiResponse(responseCode = "409", description = "Cannot remove last admin")
    })
    @PatchMapping("{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void updateRole(@PathVariable Long userId,
                           @RequestBody UserUpdateRoleDTO dto) {

        userService.updateRole(userId, dto);
    }
}
