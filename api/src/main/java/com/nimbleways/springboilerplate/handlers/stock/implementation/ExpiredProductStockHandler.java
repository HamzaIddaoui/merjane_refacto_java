package com.nimbleways.springboilerplate.handlers.stock.implementation;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
public class ExpiredProductStockHandler extends StockHandler {
    protected ExpiredProductStockHandler(ProductService productService, ProductRepository productRepository, OrderRepository orderRepository) {
        super(productService, productRepository, orderRepository);
    }

    @Override
    public void handleProduct(Product product) {
        if (isAvailable(product)) {
            productService.updateStock(product);
        } else {
            productService.handleExpiredProduct(product);
        }
    }

    @Override
    public boolean isAvailable(Product product) {
        return product.hasStock() && product.isNotExpired();
    }
}
