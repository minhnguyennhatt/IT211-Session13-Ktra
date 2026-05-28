package com.kiemtra.service;

import com.kiemtra.dto.request.ProductCreateRequest;
import com.kiemtra.dto.request.ProductPatchRequest;
import com.kiemtra.dto.request.ProductUpdateRequest;
import com.kiemtra.dto.response.PageResponse;
import com.kiemtra.dto.response.ProductResponse;

public interface ProductService {

    PageResponse<ProductResponse> getAllProducts(
            String keyword,
            int page,
            int size,
            String sortBy,
            String sortDirection
    );

    ProductResponse createProduct(ProductCreateRequest request);

    ProductResponse updateProduct(Long id, ProductUpdateRequest request);

    ProductResponse patchProduct(Long id, ProductPatchRequest request);

    void softDeleteProduct(Long id);

    void hardDeleteProduct(Long id);
}
