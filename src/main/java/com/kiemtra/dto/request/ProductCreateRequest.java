package com.kiemtra.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCreateRequest {
    @NotBlank(message = "Mã sản phẩm không được để trống")
    private String code;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    private String description;

    @NotNull(message = "Số lượng kho không được để trống")
    @Min(value = 0, message = "Số lượng kho phải lớn hơn hoặc bằng 0")
    private Integer stockQuantity;

    @NotNull(message = "Đơn giá bán không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Đơn giá bán phải lớn hơn 0")
    private Double sellingPrice;

    private String unit;

    @Min(value = 0, message = "Trọng lượng không được âm")
    private Double weight;
}
