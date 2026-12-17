package org.ajprogramming.validcare.service;

import org.ajprogramming.validcare.dto.CreateProductRequest;
import org.ajprogramming.validcare.dto.ProductResponse;
import org.ajprogramming.validcare.entity.Product;
import org.ajprogramming.validcare.exception.ResourceNotFoundException;
import org.ajprogramming.validcare.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor injection (preferred over field-level @Autowired)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getBrandName(),
                product.getCreatedAt(), product.getId(),
                product.getName(), product.getShelfLifeDays(),
                product.getSku());
    }
    public ProductResponse createProduct(CreateProductRequest request) {
        Product product = new Product();
        product.setId(request.id());
        product.setName(request.name());
        product.setBrandName(request.brandName());
        product.setShelfLifeDays(request.shelfLifeDays());
        product.setSku(request.sku());
        Product saved = productRepository.save(product);
        return toResponse(saved);
    }

    public ProductResponse getProductById(Long id) {
       Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
       return toResponse(product);
    }
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::toResponse);
    }
    public ProductResponse updateProductById(Long id, CreateProductRequest request) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        product.setName(request.name());
        product.setBrandName(request.brandName());
        product.setShelfLifeDays(request.shelfLifeDays());
        product.setSku(request.sku());
        Product updated = productRepository.save(product);
        return toResponse(updated);
    }
    public void deleteProductById(Long id) {
        if (productRepository.findById(id).isPresent()) {
            productRepository.deleteById(id);
        }
        else  {
            throw new ResourceNotFoundException("Product not found with id " + id);
        }
    }
}