package real_time_order_processing_system.demo.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import real_time_order_processing_system.demo.dto.CreateProductRequestDTO;
import real_time_order_processing_system.demo.dto.CreateProductResponseDTO;
import real_time_order_processing_system.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;


    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLOYEE')")
    public ResponseEntity<CreateProductResponseDTO> createProduct( @Valid @RequestBody CreateProductRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.creareProduct(dto));
    }
}
