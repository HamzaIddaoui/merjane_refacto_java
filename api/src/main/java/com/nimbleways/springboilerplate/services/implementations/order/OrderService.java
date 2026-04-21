package com.nimbleways.springboilerplate.services.implementations.order;

import com.nimbleways.springboilerplate.dto.product.ProcessOrderResponse;
import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.enums.ProductType;
import com.nimbleways.springboilerplate.exception.OrderNotFoundException;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class OrderService {
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    public ProcessOrderResponse processOrder(Long orderId) {
        if(orderRepository.findById(orderId).isEmpty()){
            throw new OrderNotFoundException(orderId);
        }

        Order order = orderRepository.findById(orderId).get();
        System.out.println(order);
        List<Long> ids = new ArrayList<>();
        ids.add(orderId);
        Set<Product> products = order.getItems();
        for (Product product : products) {
            if (ProductType.fromType(product.getType()).equals(ProductType.NORMAL)) {
                handleNormalProducts(product);
            }

            if (ProductType.fromType(product.getType()).equals(ProductType.SEASONAL)) {
                handleSeasonalProducts(product);
            }

            if (ProductType.fromType(product.getType()).equals(ProductType.EXPIRABLE)) {
                handleExpiredProducts(product);
            }
        }

        return new ProcessOrderResponse(order.getId());
    }

    private void handleExpiredProducts(Product product) {
        if (product.getAvailable() > 0 && product.getExpiryDate().isAfter(LocalDate.now())) {
            product.decreaseAvailability();
            productRepository.save(product);
        } else {
            productService.handleExpiredProduct(product);
        }
    }

    private void handleSeasonalProducts(Product product) {
        if ((LocalDate.now().isAfter(product.getSeasonStartDate()) && LocalDate.now().isBefore(product.getSeasonEndDate())
                && product.getAvailable() > 0)) {
            product.decreaseAvailability();
            productRepository.save(product);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }

    private void handleNormalProducts(Product product) {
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
