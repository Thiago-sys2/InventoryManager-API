package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.github.InventoryManagement.model.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {

    boolean existsByName(String name);
}
