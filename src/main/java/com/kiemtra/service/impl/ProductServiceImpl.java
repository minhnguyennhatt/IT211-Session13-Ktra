package com.kiemtra.service.impl;

import com.kiemtra.dto.request.ProductCreateRequest;
import com.kiemtra.dto.request.ProductPatchRequest;
import com.kiemtra.dto.request.ProductUpdateRequest;
import com.kiemtra.dto.response.PageResponse;
import com.kiemtra.dto.response.ProductResponse;
import com.kiemtra.entity.Product;
import com.kiemtra.exception.ResourceNotFoundException;
import com.kiemtra.repository.ProductRepository;
import com.kiemtra.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public PageResponse<ProductResponse> getAllProducts(
            String keyword,
            int page,
            int size,
            String sortBy,
            String sortDirection
    ) {
        Sort sort = sortDirection.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        String searchKeyword = keyword == null ? "" : keyword;

        Page<Product> productPage = productRepository
                .findByDeletedFalseAndNameContainingIgnoreCase(searchKeyword, pageable);

        List<ProductResponse> productResponses = productPage
                .getContent()
                .stream()
                .map(this::mapToResponse)
                .toList();

        return PageResponse.<ProductResponse>builder()
                .content(productResponses)
                .pageNumber(productPage.getNumber())
                .pageSize(productPage.getSize())
                .totalElements(productPage.getTotalElements())
                .totalPages(productPage.getTotalPages())
                .last(productPage.isLast())
                .build();
    }

    @Override
    public ProductResponse createProduct(ProductCreateRequest request) {
        if (productRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Mã sản phẩm đã tồn tại");
        }

        if (productRepository.existsBySku(request.getSku())) {
            throw new RuntimeException("SKU đã tồn tại");
        }

        Product product = Product.builder()
                .code(request.getCode())
                .name(request.getName())
                .sku(request.getSku())
                .description(request.getDescription())
                .stockQuantity(request.getStockQuantity())
                .sellingPrice(request.getSellingPrice())
                .unit(request.getUnit())
                .weight(request.getWeight())
                .active(true)
                .deleted(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {
        Product product = findProductById(id);

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setStockQuantity(request.getStockQuantity());
        product.setSellingPrice(request.getSellingPrice());
        product.setUnit(request.getUnit());
        product.setWeight(request.getWeight());
        product.setActive(request.getActive());
        product.setUpdatedAt(LocalDateTime.now());

        Product updatedProduct = productRepository.save(product);

        return mapToResponse(updatedProduct);
    }

    @Override
    public ProductResponse patchProduct(Long id, ProductPatchRequest request) {
        Product product = findProductById(id);

        if (request.getName() != null) {
            product.setName(request.getName());
        }

        if (request.getDescription() != null) {
            product.setDescription(request.getDescription());
        }

        if (request.getStockQuantity() != null) {
            if (request.getStockQuantity() < 0) {
                throw new RuntimeException("Số lượng kho không được âm");
            }
            product.setStockQuantity(request.getStockQuantity());
        }

        if (request.getSellingPrice() != null) {
            if (request.getSellingPrice() <= 0) {
                throw new RuntimeException("Đơn giá bán phải lớn hơn 0");
            }
            product.setSellingPrice(request.getSellingPrice());
        }

        if (request.getUnit() != null) {
            product.setUnit(request.getUnit());
        }

        if (request.getWeight() != null) {
            if (request.getWeight() < 0) {
                throw new RuntimeException("Trọng lượng không được âm");
            }
            product.setWeight(request.getWeight());
        }

        if (request.getActive() != null) {
            product.setActive(request.getActive());
        }

        product.setUpdatedAt(LocalDateTime.now());

        Product updatedProduct = productRepository.save(product);

        return mapToResponse(updatedProduct);
    }

    @Override
    public void softDeleteProduct(Long id) {
        Product product = findProductById(id);

        product.setDeleted(true);
        product.setActive(false);
        product.setDeletedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        productRepository.save(product);
    }

    @Override
    public void hardDeleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm có id = " + id));

        productRepository.delete(product);
    }

    private Product findProductById(Long id) {
        return productRepository.findById(id)
                .filter(product -> Boolean.FALSE.equals(product.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm có id = " + id));
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .sku(product.getSku())
                .description(product.getDescription())
                .stockQuantity(product.getStockQuantity())
                .sellingPrice(product.getSellingPrice())
                .unit(product.getUnit())
                .weight(product.getWeight())
                .active(product.getActive())
                .deleted(product.getDeleted())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}