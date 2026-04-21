package com.nimbleways.springboilerplate.handlers.stock;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

public abstract class StockHandler {

    protected final ProductService productService;


    protected final ProductRepository productRepository;


    protected final OrderRepository orderRepository;

    protected StockHandler(ProductService productService, ProductRepository productRepository, OrderRepository orderRepository) {
        this.productService = productService;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public abstract void handleProduct(Product product);
    public abstract boolean isAvailable(Product product);
}
