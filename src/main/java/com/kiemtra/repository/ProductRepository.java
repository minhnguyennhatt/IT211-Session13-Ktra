package com.kiemtra.repository;

import com.kiemtra.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByCode(String code);

    boolean existsBySku(String sku);

    Page<Product> findByDeletedFalseAndNameContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );
}
