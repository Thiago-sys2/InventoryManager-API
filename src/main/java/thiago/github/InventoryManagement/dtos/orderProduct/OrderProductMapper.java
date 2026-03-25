package thiago.github.InventoryManagement.dtos.orderProduct;

import org.springframework.stereotype.Component;
import thiago.github.InventoryManagement.model.OrderProduction;

@Component
public class OrderProductMapper {

    public OrderProductResponseDTO toDTO(OrderProduction orderProduction) {
        OrderProductResponseDTO dto = new OrderProductResponseDTO();
        dto.setId(orderProduction.getId());
        dto.setProductName(orderProduction.getProduct().getName());
        dto.setProductId(orderProduction.getProduct().getId());
        dto.setQuantity(orderProduction.getQuantity());
        dto.setStatus(orderProduction.getStatus());
        dto.setCreatedAt(orderProduction.getCreatedAt());
        dto.setUpdatedAt(orderProduction.getUpdatedAt());

        return dto;
    }

    public OrderProduction toEntity(OrderProductCreateDTO dto) {
        OrderProduction orderProduction = new OrderProduction();
        orderProduction.setQuantity(dto.getQuantity());

        return orderProduction;
    }
}
