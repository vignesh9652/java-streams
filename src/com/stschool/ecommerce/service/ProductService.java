package com.stschool.ecommerce.service;

import com.stschool.ecommerce.model.Product;

import java.util.List;

public interface ProductService {
    public List<Product> getAvailableProducts(boolean isAvailble);
    public List<Product> getProductsByCategory(String category);
    public List<Product> getProductsPriceGreaterThanValue(int Price);
    public List<String> getAllProductsNames();
    public int getCountOfAvailableProducts();
    public  List<Product> getProductsByCompany(String Company);
 }
