package org.example.shop.service;

import lombok.RequiredArgsConstructor;
import org.example.shop.model.Cart;
import org.example.shop.model.CartItem;
import org.example.shop.model.Product;
import org.example.shop.repository.CartRepository;
import org.example.shop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public Cart getCartByUser(Long userId) {
        return cartRepository.findByUserId(userId).orElseThrow(()-> new RuntimeException("Cart not found"));
    }

    public Cart addItemToCart(Long userId, Long productId, int quantity) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(()-> new RuntimeException("Cart not found"));

        Product product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("Product not found"));

        Optional<CartItem> existingItem = cart.getCartItems().stream().filter(i -> i.getProduct().getId().equals(productId)
                ).findFirst();


        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
        } else {
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setPriceSnapshot(product.getPrice());
            newItem.setCart(cart);
            cart.getCartItems().add(newItem);
        }

        return cartRepository.save(cart);
    }

    public Cart removeItemFromCart(Long userId, Long productId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getCartItems().removeIf(i -> i.getProduct().getId().equals(productId));

        return cartRepository.save(cart);
    }

    public void clearCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Cart not found"));
        cart.getCartItems().clear();

        cartRepository.save(cart);
    }
}
