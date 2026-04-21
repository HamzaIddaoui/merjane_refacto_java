package com.nimbleways.springboilerplate.handlers.stock;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

public abstract class StockHandler {
    @Autowired
    protected ProductService productService;

    @Autowired
    protected ProductRepository productRepository;

    @Autowired
    protected OrderRepository orderRepository;

    protected abstract void handleProduct(Product product);
    public void handleExpiredProducts(Product product) {
        if (product.isAvailable() && product.getExpiryDate().isAfter(LocalDate.now())) {
            productService.updateStock(product);
        } else {
            productService.handleExpiredProduct(product);
        }
    }

    public void handleSeasonalProducts(Product product) {
        if ((LocalDate.now().isAfter(product.getSeasonStartDate()) && LocalDate.now().isBefore(product.getSeasonEndDate())
                && product.isAvailable())) {
            productService.updateStock(product);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }

    public void handleNormalProducts(Product product) {
        if (product.isAvailable()) {
            productService.updateStock(product);
        } else {
            int leadTime = product.getLeadTime();
            if (leadTime > 0) {
                productService.notifyDelay(leadTime, product);
            }
        }
    }
}
