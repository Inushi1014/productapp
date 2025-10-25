package com.example.productapp.service;

import com.example.productapp.DTO.ProductDTO;
import com.example.productapp.model.Product;

import java.util.List;

public interface ProductService {

    Product addProduct(ProductDTO productDTO);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(String category);

    void deleteProductByName(String name);
}
