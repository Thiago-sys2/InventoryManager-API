package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiago.github.InventoryManagement.model.StructureProductionItem;

public interface StructureProductionItemRepository extends JpaRepository<StructureProductionItem, Long> {
}
