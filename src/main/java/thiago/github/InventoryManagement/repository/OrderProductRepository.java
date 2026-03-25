package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.github.InventoryManagement.model.OrderProduction;

public interface OrderProductRepository extends JpaRepository<OrderProduction, Long> {
}
