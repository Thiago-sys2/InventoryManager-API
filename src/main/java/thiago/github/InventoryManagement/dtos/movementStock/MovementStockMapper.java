package thiago.github.InventoryManagement.dtos.movementStock;

import org.springframework.stereotype.Component;
import thiago.github.InventoryManagement.model.MovementStock;

@Component
public class MovementStockMapper {

    public MovementStockResponseDTO toDTO(MovementStock movementStock) {
        MovementStockResponseDTO dto = new MovementStockResponseDTO();
        dto.setId(movementStock.getId());
        dto.setQuantity(movementStock.getQuantity());
        dto.setType(movementStock.getType());
        dto.setReason(movementStock.getReason());

        return dto;
    }

    public MovementStock toEntity(MovementStockCreateDTO dto) {
        MovementStock movementStock = new MovementStock();
        movementStock.setQuantity(dto.getQuantity());
        movementStock.setType(dto.getType());
        movementStock.setReason(dto.getReason());

        return movementStock;
    }
}
