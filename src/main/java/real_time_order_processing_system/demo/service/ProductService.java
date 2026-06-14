package real_time_order_processing_system.demo.service;

import org.springframework.stereotype.Service;
import real_time_order_processing_system.demo.dto.CreateProductRequestDTO;
import real_time_order_processing_system.demo.dto.CreateProductResponseDTO;
import real_time_order_processing_system.demo.entity.Product;
import real_time_order_processing_system.demo.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public CreateProductResponseDTO creareProduct(CreateProductRequestDTO dto){
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());

        productRepository.save(product);
        return CreateProductResponseDTO.builder()
                .productId(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .build();
    }
}
