package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.github.InventoryManagement.model.MovementStock;

public interface MovementStockRepository extends JpaRepository<MovementStock, Long> {
}
