package thiago.github.InventoryManagement.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.stock.StockMapper;
import thiago.github.InventoryManagement.dtos.stock.StockResponseDTO;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.Stock;
import thiago.github.InventoryManagement.repository.MaterialRepository;
import thiago.github.InventoryManagement.repository.StockRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class StockService {

    private final StockRepository stockRepository;
    private final MaterialRepository materialRepository;
    private final StockMapper stockMapper;

    public List<StockResponseDTO> findAllStocks() {
        return stockRepository.findAll()
                .stream()
                .map(stockMapper::toDTO)
                .toList();
    }

    public StockResponseDTO findByMaterialId(Long materialId) {

        Stock stock = stockRepository.findByMaterialId(materialId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Stock not found for the given material."
                ));

        if (stock.getQuantity().compareTo(BigDecimal.ZERO) < 0) {
            throw new ApiExceptions(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Invalid stock state: negative quantity."
            );
        }

        return stockMapper.toDTO(stock);
    }
}
