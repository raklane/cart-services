package com.rakesh.cartservice.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

/**
 * Cart entity represents a shopping cart in the system.
 * @Entity marks this class as a JPA entity, which means it will be stored in the database
 * @Data is a Lombok annotation that automatically generates:
 *      - getters and setters for all fields
 *      - toString() method
 *      - equals() and hashCode() methods
 *      - required constructors
 */
@Entity
@Data
public class Cart {
    /**
     * Primary key for the cart entity
     * @Id marks this as the primary key
     * @GeneratedValue specifies that the ID should be automatically generated
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * List of items in the cart
     * @OneToMany establishes a one-to-many relationship with CartItem
     * mappedBy indicates that the Cart is mapped by the 'cart' field in CartItem
     * cascade = CascadeType.ALL means all operations (create, update, delete) will cascade to cart items
     * orphanRemoval = true means if an item is removed from the list, it will be deleted from the database
     */
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    /**
     * Current status of the cart
     * Possible values: NEW, CHECKOUT, COMPLETED
     */
    private String status = "NEW";

    /**
     * Total amount of all items in the cart
     * This is updated whenever items are added, removed, or quantities are changed
     */
    private double totalAmount = 0.0;
}

