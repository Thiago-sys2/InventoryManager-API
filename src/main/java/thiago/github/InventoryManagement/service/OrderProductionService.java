package thiago.github.InventoryManagement.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.orderProduct.OrderProductCreateDTO;
import thiago.github.InventoryManagement.dtos.orderProduct.OrderProductMapper;
import thiago.github.InventoryManagement.dtos.orderProduct.OrderProductResponseDTO;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.OrderProduction;
import thiago.github.InventoryManagement.model.Product;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.model.enums.StatusProduction;
import thiago.github.InventoryManagement.repository.OrderProductRepository;
import thiago.github.InventoryManagement.repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderProductionService {

    private final OrderProductRepository orderProductRepository;
    private final ProductRepository productRepository;
    private final OrderProductMapper orderProductMapper;


    public OrderProductResponseDTO createOrder(Long productId, OrderProductCreateDTO dto) {

        if (dto == null) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Request body cannot null.");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));

        if (dto.getQuantity() == null || dto.getQuantity() <= 0) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "The quantity to be produced cannot be negative."
            );
        }

        if (product.getStatus() == Status.INACTIVE) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Creating an order for an inactive product is not allowed."
            );
        }

        OrderProduction orderProduction = orderProductMapper.toEntity(dto);

        orderProduction.setProduct(product);
        orderProduction.setStatus(StatusProduction.CREATED);
        orderProduction.setCreatedAt(LocalDateTime.now());

        orderProduction = orderProductRepository.save(orderProduction);

        return orderProductMapper.toDTO(orderProduction);
    }

    public OrderProductResponseDTO updateOrder(Long orderId) {
        OrderProduction orderProduction = orderProductRepository.findById(orderId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Order Product not found."
                ));

        if (orderProduction.getStatus() == StatusProduction.IN_PRODUCTION) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "It is not permitted to update a product that is already in production."
            );
        }

        orderProduction.setUpdatedAt(LocalDateTime.now());

        OrderProduction orderUpdate = orderProductRepository.save(orderProduction);

        return orderProductMapper.toDTO(orderUpdate);
    }

    public OrderProductResponseDTO findByIdOrder(Long orderId) {
        OrderProduction orderProduction = orderProductRepository.findById(orderId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Order Product not found."
                ));

        return orderProductMapper.toDTO(orderProduction);
    }

    public List<OrderProductResponseDTO> findAllOrders() {
        return orderProductRepository.findAll()
                .stream()
                .map(orderProductMapper::toDTO)
                .toList();
    }

    public void startOrder(Long orderId) {
        OrderProduction orderProduction = orderProductRepository.findById(orderId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Order Production not found."
                ));

        if (orderProduction.getStatus() != StatusProduction.CREATED) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "It is not possible to start an order that is completed, canceled, or already in production."
            );
        }

        orderProduction.setStatus(StatusProduction.IN_PRODUCTION);
        orderProduction.setStartedAt(LocalDateTime.now());

        orderProductRepository.save(orderProduction);
    }

    public void finishOrder(Long orderId) {
        OrderProduction orderProduction = orderProductRepository.findById(orderId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Order Production not found."
                ));

        if (orderProduction.getStatus() != StatusProduction.IN_PRODUCTION) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "It is not possible to finalize an order if it has not yet been started."
            );
        }

        orderProduction.setStatus(StatusProduction.COMPLETED);
        orderProduction.setFinishedAt(LocalDateTime.now());

        orderProductRepository.save(orderProduction);
    }

    public void cancelOrder(Long orderId) {
        OrderProduction orderProduction = orderProductRepository.findById(orderId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Order Production not found;"
                ));

        if (orderProduction.getStatus() == StatusProduction.CANCELLED ||
                orderProduction.getStatus() == StatusProduction.COMPLETED) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "It is not possible to cancel an order that has already been canceled or finalized."
            );
        }

        orderProduction.setStatus(StatusProduction.CANCELLED);

        orderProductRepository.save(orderProduction);
    }
}
