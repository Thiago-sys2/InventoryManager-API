package thiago.github.InventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import thiago.github.InventoryManagement.model.StructureProduction;

import java.util.Optional;

public interface StructureProductionRepository extends JpaRepository<StructureProduction, Long> {
    boolean existsByProductId(Long productId);

    @Query("""
    SELECT sp FROM StructureProduction sp
    LEFT JOIN FETCH sp.items
    WHERE sp.id = :id
    """)
    Optional<StructureProduction> findByIdWithItems(Long id);
}
