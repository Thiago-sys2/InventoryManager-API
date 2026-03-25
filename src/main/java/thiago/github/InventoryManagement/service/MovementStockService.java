package thiago.github.InventoryManagement.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.movementStock.MovementStockCreateDTO;
import thiago.github.InventoryManagement.dtos.movementStock.MovementStockMapper;
import thiago.github.InventoryManagement.dtos.movementStock.MovementStockResponseDTO;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.MovementStock;
import thiago.github.InventoryManagement.model.Stock;
import thiago.github.InventoryManagement.repository.MovementStockRepository;
import thiago.github.InventoryManagement.repository.StockRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class MovementStockService {

    private final MovementStockRepository movementStockRepository;
    private final StockRepository stockRepository;
    private final MovementStockMapper movementStockMapper;

    public MovementStockResponseDTO createMovementStock(Long stockId, MovementStockCreateDTO dto) {

        if (dto.getQuantity().compareTo(BigDecimal.ZERO) < 0) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero."
            );
        }

        if (dto.getType() == null) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Movement type is mandatory."
            );
        }

        Stock stock = stockRepository.findById(stockId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Stock not found."
                ));

        BigDecimal currentQuantity = stock.getQuantity();
        BigDecimal newQuantity;

        switch (dto.getType()) {
            case ENTRY -> {
                newQuantity = currentQuantity.add(dto.getQuantity());
            }

            case EXIT -> {
                newQuantity = currentQuantity.subtract(dto.getQuantity());

                if (newQuantity.compareTo(BigDecimal.ZERO) < 0) {
                    throw new ApiExceptions(
                            HttpStatus.BAD_REQUEST,
                            "Quantity cannot receive negative values."
                    );
                }
            }

            case ADJUSTMENT -> {
                if (dto.getReason() == null || dto.getReason().isBlank()) {
                    throw new ApiExceptions(
                            HttpStatus.BAD_REQUEST,
                            "A justification for the adjustment must be provided."
                    );
                }

                newQuantity = dto.getQuantity();
            }

            default -> throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Invalid movement type."
            );
        }

        stock.setQuantity(newQuantity);
        stockRepository.save(stock);

        MovementStock movement = movementStockMapper.toEntity(dto);
        movement.setStock(stock);
        movement.setCreatedAt(LocalDateTime.now());

        movement = movementStockRepository.save(movement);

        return movementStockMapper.toDTO(movement);
    }

    public MovementStockResponseDTO findByIdMovements(Long movementStockId) {
        MovementStock movementStock = movementStockRepository.findById(movementStockId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Movement stock not found."
                ));

        return movementStockMapper.toDTO(movementStock);
    }

    public List<MovementStockResponseDTO> findAllMovements() {
        return movementStockRepository.findAll()
                .stream()
                .map(movementStockMapper::toDTO)
                .toList();
    }
}
