package com.klu.workbook.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.workbook.model.Product;
import com.klu.workbook.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public List<Product> getProductsAbovePrice(double price)
    {
        return repo.getProductsAbovePrice(price);
    }

    public List<Product> getProductsByName(String name)
    {
        return repo.getProductsByName(name);
    }
}