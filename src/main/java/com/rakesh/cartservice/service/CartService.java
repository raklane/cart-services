package com.rakesh.cartservice.service;

import com.rakesh.cartservice.model.Cart;
import com.rakesh.cartservice.model.CartItem;
import com.rakesh.cartservice.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.Optional;

/**
 * Service class that handles business logic for shopping cart operations.
 * @Service marks this as a Spring service component for business logic
 */
@Service
public class CartService {
    /**
     * Repository for cart operations, automatically injected by Spring
     * @Autowired handles dependency injection of CartRepository
     */
    @Autowired
    private CartRepository cartRepository;

    /**
     * Creates a new empty shopping cart
     * @return the newly created cart
     */
    public Cart createCart() {
        Cart cart = new Cart();
        return cartRepository.save(cart);
    }

    /**
     * Retrieves a cart by its ID
     * @param id the ID of the cart to retrieve
     * @return Optional containing the cart if found, empty Optional otherwise
     */
    public Optional<Cart> getCart(Long id) {
        return cartRepository.findById(id);
    }

    /**
     * Adds a new item to a cart
     * @param cartId ID of the cart to add the item to
     * @param productId ID of the product to add
     * @param quantity quantity of the product
     * @param unitPrice price per unit of the product
     * @return updated cart with the new item
     * @throws RuntimeException if cart is not found
     */
    @Transactional
    public Cart addItem(Long cartId, Long productId, int quantity, double unitPrice) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = new CartItem();
        item.setProductId(productId);
        item.setQuantity(quantity);
        item.setUnitPrice(unitPrice);
        item.setSubtotal(quantity * unitPrice);
        item.setCart(cart);

        cart.getItems().add(item);
        cart.setTotalAmount(cart.getItems().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum());

        return cartRepository.save(cart);
    }

    /**
     * Updates the quantity of an item in the cart
     * @param cartId ID of the cart
     * @param productId ID of the product to update
     * @param quantity new quantity
     * @return updated cart
     * @throws RuntimeException if cart or item is not found
     */
    @Transactional
    public Cart updateItem(Long cartId, Long productId, int quantity) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        item.setQuantity(quantity);
        item.setSubtotal(quantity * item.getUnitPrice());

        cart.setTotalAmount(cart.getItems().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum());

        return cartRepository.save(cart);
    }

    /**
     * Removes an item from the cart
     * @param cartId ID of the cart
     * @param productId ID of the product to remove
     * @return updated cart
     * @throws RuntimeException if cart is not found
     */
    @Transactional
    public Cart removeItem(Long cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getItems().removeIf(item -> item.getProductId().equals(productId));
        cart.setTotalAmount(cart.getItems().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum());

        return cartRepository.save(cart);
    }

    /**
     * Deletes an entire cart
     * @param cartId ID of the cart to delete
     */
    public void deleteCart(Long cartId) {
        cartRepository.deleteById(cartId);
    }

    /**
     * Changes cart status to CHECKOUT
     * @param cartId ID of the cart to checkout
     * @return updated cart
     * @throws RuntimeException if cart is not found
     */
    @Transactional
    public Cart checkoutCart(Long cartId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        cart.setStatus("CHECKOUT");
        return cartRepository.save(cart);
    }
}
