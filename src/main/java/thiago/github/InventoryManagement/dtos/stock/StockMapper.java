package thiago.github.InventoryManagement.dtos.stock;

import org.springframework.stereotype.Component;
import thiago.github.InventoryManagement.model.Material;
import thiago.github.InventoryManagement.model.Stock;

@Component
public class StockMapper {

    public StockResponseDTO toDTO(Stock stock) {
        StockResponseDTO dto = new StockResponseDTO();
        dto.setId(stock.getId());
        dto.setQuantity(stock.getQuantity());
        dto.setMaterialId(stock.getMaterial().getId());

        return dto;
    }

    public Stock toEntity(StockCreateDTO dto) {
        Stock stock = new Stock();
        stock.setQuantity(dto.getQuantity());

        Material material = new Material();
        material.setId(dto.getMaterialId());

        stock.setMaterial(material);

        return stock;
    }
}
