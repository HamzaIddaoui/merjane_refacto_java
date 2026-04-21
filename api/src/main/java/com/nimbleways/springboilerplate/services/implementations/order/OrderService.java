package com.nimbleways.springboilerplate.services.implementations.order;

import com.nimbleways.springboilerplate.dto.product.ProcessOrderResponse;
import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.enums.ProductType;
import com.nimbleways.springboilerplate.exception.OrderNotFoundException;
import com.nimbleways.springboilerplate.handlers.stock.StockHandler;
import com.nimbleways.springboilerplate.handlers.stock.implementation.ExpiredProductStockHandler;
import com.nimbleways.springboilerplate.handlers.stock.implementation.NormalProductStockHandler;
import com.nimbleways.springboilerplate.handlers.stock.implementation.SeasonalProductStockHandler;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OrderService {

    private final OrderRepository orderRepository;
    private final ExpiredProductStockHandler expiredProductStockHandler;
    private final SeasonalProductStockHandler seasonalProductStockHandler;
    private final NormalProductStockHandler normalProductStockHandler;

    public OrderService(OrderRepository orderRepository, ExpiredProductStockHandler expiredProductStockHandler, SeasonalProductStockHandler seasonalProductStockHandler, NormalProductStockHandler normalProductStockHandler) {
        this.orderRepository = orderRepository;
        this.expiredProductStockHandler = expiredProductStockHandler;
        this.seasonalProductStockHandler = seasonalProductStockHandler;
        this.normalProductStockHandler = normalProductStockHandler;
    }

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
                normalProductStockHandler.handleProduct(product);
            }

            if (ProductType.fromType(product.getType()).equals(ProductType.SEASONAL)) {
                seasonalProductStockHandler.handleProduct(product);
            }

            if (ProductType.fromType(product.getType()).equals(ProductType.EXPIRABLE)) {
                expiredProductStockHandler.handleProduct(product);
            }
        }

        return new ProcessOrderResponse(order.getId());
    }
}
