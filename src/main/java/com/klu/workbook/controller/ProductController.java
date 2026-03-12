package com.klu.workbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.workbook.model.Product;
import com.klu.workbook.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/aboveprice/{price}")
    public List<Product> getProductsAbovePrice(@PathVariable double price)
    {
        return service.getProductsAbovePrice(price);
    }

    @GetMapping("/search/{name}")
    public List<Product> getProductsByName(@PathVariable String name)
    {
        return service.getProductsByName(name);
    }
}