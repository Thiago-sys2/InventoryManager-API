package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.github.InventoryManagement.model.Stock;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {
    Optional<Stock> findByMaterialId(Long materialId);
}
