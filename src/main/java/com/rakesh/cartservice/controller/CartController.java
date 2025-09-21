package com.rakesh.cartservice.controller;

import com.rakesh.cartservice.model.Cart;
import com.rakesh.cartservice.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for handling cart-related HTTP requests
 * @RestController combines @Controller and @ResponseBody, indicating that this class handles REST requests
 * @RequestMapping("/api/carts") sets the base URL path for all endpoints in this controller
 */
@RestController
@RequestMapping("/api/carts")
public class CartController {

    /**
     * Service layer for cart operations, automatically injected by Spring
     */
    @Autowired
    private CartService cartService;

    /**
     * Creates a new shopping cart
     * HTTP POST /api/carts
     * @return ResponseEntity containing the newly created cart
     */
    @PostMapping
    public ResponseEntity<Cart> createCart() {
        return ResponseEntity.ok(cartService.createCart());
    }

    /**
     * Retrieves a cart by its ID
     * HTTP GET /api/carts/{id}
     * @param id the ID of the cart to retrieve
     * @return ResponseEntity containing the cart if found, or 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cart> getCart(@PathVariable Long id) {
        return cartService.getCart(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Adds an item to a cart
     * HTTP POST /api/carts/{id}/items
     * @param id ID of the cart
     * @param productId ID of the product to add
     * @param quantity quantity of the product
     * @param unitPrice price per unit of the product
     * @return ResponseEntity containing the updated cart
     */
    @PostMapping("/{id}/items")
    public ResponseEntity<Cart> addItem(
            @PathVariable Long id,
            @RequestParam Long productId,
            @RequestParam int quantity,
            @RequestParam double unitPrice) {
        return ResponseEntity.ok(cartService.addItem(id, productId, quantity, unitPrice));
    }

    /**
     * Updates the quantity of an item in the cart
     * HTTP PUT /api/carts/{id}/items/{productId}
     * @param id ID of the cart
     * @param productId ID of the product to update
     * @param quantity new quantity
     * @return ResponseEntity containing the updated cart
     */
    @PutMapping("/{id}/items/{productId}")
    public ResponseEntity<Cart> updateItem(
            @PathVariable Long id,
            @PathVariable Long productId,
            @RequestParam int quantity) {
        return ResponseEntity.ok(cartService.updateItem(id, productId, quantity));
    }

    /**
     * Removes an item from the cart
     * HTTP DELETE /api/carts/{id}/items/{productId}
     * @param id ID of the cart
     * @param productId ID of the product to remove
     * @return ResponseEntity containing the updated cart
     */
    @DeleteMapping("/{id}/items/{productId}")
    public ResponseEntity<Cart> removeItem(
            @PathVariable Long id,
            @PathVariable Long productId) {
        return ResponseEntity.ok(cartService.removeItem(id, productId));
    }

    /**
     * Deletes an entire cart
     * HTTP DELETE /api/carts/{id}
     * @param id ID of the cart to delete
     * @return ResponseEntity with no content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Checks out a cart
     * HTTP POST /api/carts/{id}/checkout
     * @param id ID of the cart to checkout
     * @return ResponseEntity containing the updated cart
     */
    @PostMapping("/{id}/checkout")
    public ResponseEntity<Cart> checkoutCart(@PathVariable Long id) {
        return ResponseEntity.ok(cartService.checkoutCart(id));
    }
}
