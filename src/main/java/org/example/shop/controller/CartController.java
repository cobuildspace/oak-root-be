package org.example.shop.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.shop.dto.CartDto;
import org.example.shop.model.Cart;
import org.example.shop.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    @GetMapping("/{userId}")
    public ResponseEntity<Cart> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCartByUser(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<Cart> addCart(@Valid @RequestBody CartDto cart) {
        return ResponseEntity.ok(cartService.addItemToCart(cart.userId, cart.productId, cart.quantity));
    }

    @PutMapping("/update")
    public ResponseEntity<Cart> updateCart(@Valid @RequestBody CartDto cart) {
        return ResponseEntity.ok(cartService.addItemToCart(cart.userId, cart.productId, cart.quantity));
    }

    //Remove item from the cart
    @DeleteMapping("/delete")
    public ResponseEntity<Cart> deleteCart(@Valid @RequestBody CartDto cart) {
        return ResponseEntity.ok(cartService.removeItemFromCart(cart.userId, cart.productId));
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
