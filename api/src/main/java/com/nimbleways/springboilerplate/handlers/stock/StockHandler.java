package com.nimbleways.springboilerplate.handlers.stock;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

public class StockHandler {
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;
    public void handleExpiredProducts(Product product) {
        if (product.isAvailable() && product.getExpiryDate().isAfter(LocalDate.now())) {
            product.decreaseAvailability();
            productRepository.save(product);
        } else {
            productService.handleExpiredProduct(product);
        }
    }

    public void handleSeasonalProducts(Product product) {
        if ((LocalDate.now().isAfter(product.getSeasonStartDate()) && LocalDate.now().isBefore(product.getSeasonEndDate())
                && product.isAvailable())) {
            product.decreaseAvailability();
            productRepository.save(product);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }

    public void handleNormalProducts(Product product) {
        if (product.isAvailable()) {
            product.decreaseAvailability();
            productRepository.save(product);
        } else {
            int leadTime = product.getLeadTime();
            if (leadTime > 0) {
                productService.notifyDelay(leadTime, product);
            }
        }
    }
}
