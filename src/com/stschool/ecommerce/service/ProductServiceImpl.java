package com.stschool.ecommerce.service;

import com.stschool.ecommerce.model.Product;
import com.stschool.ecommerce.repository.ProductRepository;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAvailableProducts(boolean isAvailble) {
        return productRepository.findAll().stream().filter(p -> p.isAvailable() == isAvailble).toList();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findAll().stream().filter(p -> p.getCategory().equals(category)).toList();
    }

    @Override
    public List<Product> getProductsPriceGreaterThanValue(int Price) {
        return productRepository.findAll().stream().filter(p -> p.getMaxRetailPrice() > Price).toList();
    }

    @Override
    public List<String> getAllProductsNames() {
        return productRepository.findAll().stream().map(Product::getName).toList();
    }

    @Override
    public int getCountOfAvailableProducts() {
        return (int) productRepository.findAll().stream().filter(p-> p.isAvailable()).count();
    }

    @Override
    public List<Product> getProductsByCompany(String Company) {
        return productRepository.findAll().stream().filter(p -> p.getCompany().equals(Company)).toList();
    }
}