package thiago.github.InventoryManagement.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import thiago.github.InventoryManagement.dtos.product.*;
import thiago.github.InventoryManagement.exceptions.ApiExceptions;
import thiago.github.InventoryManagement.model.Product;
import thiago.github.InventoryManagement.model.enums.Status;
import thiago.github.InventoryManagement.repository.ProductRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponseDTO createProduct(ProductCreateDTO dto) {
        if (dto == null) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "Request body cannot be null."
            );
        }

        if (productRepository.existsByName(dto.getName())) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "This name already exists."
            );
        }

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "The name is required."
            );
        }

        if (dto.getPrice() == null || dto.getPrice() < 0) {
            throw new ApiExceptions(
                    HttpStatus.BAD_REQUEST,
                    "The price cannot have a negative value."
            );
        }

        Product product = productMapper.toEntity(dto);

        product.setStatus(Status.ACTIVE);
        product.setCreatedAt(LocalDateTime.now());

        product = productRepository.save(product);
        return productMapper.toDTO(product);
    }

    public ProductResponseDTO updateProduct(Long productId, ProductUpdateDTO dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));

        if (product.getStatus() == Status.INACTIVE) {
            throw new ApiExceptions(
                    HttpStatus.CONFLICT,
                    "It is not possible to modify a product that is deactivated."
            );
        }

        if (dto.getName() != null && !dto.getName().isBlank()){

            if (!product.getName().equals(dto.getName()) &&
                    productRepository.existsByName(dto.getName())){
                throw new ApiExceptions(
                        HttpStatus.CONFLICT,
                        "There is already a product with that name"
                );
            }

            product.setName(dto.getName());
         }

        if (dto.getPrice() != null && dto.getPrice() >= 0) {
            product.setPrice(dto.getPrice());
        }

        if (dto.getDescription() != null && !dto.getDescription().isBlank()) {
            product.setDescription(dto.getDescription());
        }

        product.setUpdateAt(LocalDateTime.now());

        Product productUpdate = productRepository.save(product);

        return productMapper.toDTO(productUpdate);
    }

    public List<ProductResponseDTO> findAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }

    public ProductResponseDTO findByIdProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));

        return productMapper.toDTO(product);
    }

    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));

        productRepository.delete(product);
    }

    public void changeStatus(ProductStatusDTO dto, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiExceptions(
                        HttpStatus.NOT_FOUND,
                        "Product not found."
                ));

        if (product.getStatus() == dto.getStatus()) {
            return;
        }

        product.setStatus(dto.getStatus());

        productRepository.save(product);
    }
}
