package com.kiemtra.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ProductResponse {

    private Long id;

    private String code;

    private String name;

    private String sku;

    private String description;

    private Integer stockQuantity;

    private Double sellingPrice;

    private String unit;

    private Double weight;

    private Boolean active;

    private Boolean deleted;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
