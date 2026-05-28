package com.kiemtra.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductPatchRequest {

    private String name;

    private String description;

    private Integer stockQuantity;

    private Double sellingPrice;

    private String unit;

    private Double weight;

    private Boolean active;
}
