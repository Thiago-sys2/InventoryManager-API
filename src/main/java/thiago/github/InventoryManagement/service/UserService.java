package thiago.github.InventoryManagement.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.user.UserUpdateRoleDTO;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.User;
import thiago.github.InventoryManagement.model.enums.Role;
import thiago.github.InventoryManagement.repository.UserRepository;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public void updateRole(Long userId, UserUpdateRoleDTO dto) {

        if (dto.getRole() == null) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Role is required."
            );
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "User not found."
                ));

        if (user.getRole() == Role.ROLE_ADMIN && dto.getRole() != Role.ROLE_ADMIN) {
            long adminCount = userRepository.countByRole(Role.ROLE_ADMIN);

            if (adminCount <= 1) {
                throw new ApiExceptions(
                        HttpStatus.CONFLICT,
                        "Cannot remove the last admin."
                );
            }
        }

        user.setRole(dto.getRole());

        userRepository.save(user);
    }
}
