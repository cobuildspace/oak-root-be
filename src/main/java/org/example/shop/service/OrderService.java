package org.example.shop.service;

import lombok.RequiredArgsConstructor;
import org.example.shop.model.Cart;
import org.example.shop.model.Order;
import org.example.shop.model.OrderItem;
import org.example.shop.repository.CartRepository;
import org.example.shop.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;

    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderRepository.findByUserId(userId);
    }
    public Order placeOrder(Long userId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Cart not found"));

        Order order = new Order();
        order.setUser(cart.getUser());
        order.setStatus("CREATED");
        order.setTotalAmount(cart.getCartItems().stream()
                .mapToDouble(i -> BigDecimal.valueOf(i.getQuantity())
                        .multiply(i.getPriceSnapshot())
                        .doubleValue())
                .sum());

        List<OrderItem> orderItems = cart.getCartItems().stream().map(item -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setTitle(item.getProduct().getTitle());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setUnitPrice(item.getPriceSnapshot());
            BigDecimal subTotal = BigDecimal.valueOf(item.getQuantity()).multiply(item.getPriceSnapshot());
            orderItem.setSubTotal(subTotal.intValue());
            orderItem.setOrder(order);
            orderItem.setProduct(item.getProduct());
            return orderItem;
        }).collect(Collectors.toList());
        order.setOrderItems(orderItems);
        cart.getCartItems().clear();

        return orderRepository.save(order);
    }
}
