package com.stschool.ecommerce.controller;

import com.stschool.ecommerce.repository.ProductRepository;
import com.stschool.ecommerce.service.ProductServiceImpl;
import com.stschool.ecommerce.util.CsvReader;

import java.io.IOException;

public class ProductController {
    public static void main(String[] args) throws IOException {
        CsvReader csvReader = new CsvReader();
        ProductRepository productRepository = new ProductRepository(csvReader);
        ProductServiceImpl productServiceImpl = new ProductServiceImpl(productRepository);

        //System.out.println(productServiceImpl.getAvailableProducts(true));
        System.out.println("------------------------------------------------");
        System.out.println(productServiceImpl.getProductsByCategory("Electronics"));
        System.out.println("------------------------------------------------");
        System.out.println(productServiceImpl.getProductsPriceGreaterThanValue(10000));
        System.out.println("------------------------------------------------");
        System.out.println(productServiceImpl.getAllProductsNames());
        System.out.println("------------------------------------------------------------------------------");
        System.out.println(productServiceImpl.getCountOfAvailableProducts());
        System.out.println("-----------------------------------------------------------------");
        System.out.println(productServiceImpl.getProductsByCompany("Apple"));
    }
}
