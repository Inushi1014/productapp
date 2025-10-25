package com.example.productapp.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    @NotBlank(message = "Product name cannot be blank")
    private String productName;

    @NotBlank(message = "Category cannot be blank")
    private String category;

    @Min(value = 1, message = "Price must be greater than or equal to 1")
    private double price;

    @Min(value = 1, message = "Quantity must be greater than or equal to 1")
    private int quantity;
}

