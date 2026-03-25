package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.github.InventoryManagement.model.User;
import thiago.github.InventoryManagement.model.enums.Role;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    long countByRole(Role role);
}
