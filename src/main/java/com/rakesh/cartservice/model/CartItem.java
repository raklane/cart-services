package com.rakesh.cartservice.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * CartItem entity represents an item in a shopping cart.
 * @Entity marks this class as a JPA entity that will be stored in the database
 * @Data is a Lombok annotation that automatically generates:
 *      - getters and setters for all fields
 *      - toString() method
 *      - equals() and hashCode() methods
 *      - required constructors
 */
@Entity
@Data
public class CartItem {
    /**
     * Primary key for the cart item entity
     * @Id marks this as the primary key
     * @GeneratedValue specifies that the ID should be automatically generated
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Reference to the product ID in the product service/database
     * This would typically link to a Product entity in a microservices architecture
     */
    private Long productId;

    /**
     * Quantity of the product in the cart
     */
    private int quantity;

    /**
     * Unit price of the product at the time it was added to the cart
     * We store this separately from the product price in case the product price changes later
     */
    private double unitPrice;

    /**
     * Subtotal for this item (quantity * unitPrice)
     * This is updated whenever the quantity changes
     */
    private double subtotal;

    /**
     * Reference to the parent Cart entity
     * @ManyToOne indicates that many CartItems can belong to one Cart
     * @JoinColumn specifies the foreign key column in the database
     * @JsonIgnore prevents infinite recursion when converting to JSON
     */
    @ManyToOne
    @JoinColumn(name = "cart_id")
    @JsonIgnore
    private Cart cart;
}
