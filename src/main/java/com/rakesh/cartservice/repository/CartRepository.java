package com.rakesh.cartservice.repository;

import com.rakesh.cartservice.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Cart entity operations
 * Extends JpaRepository which provides:
 * - Basic CRUD operations (Create, Read, Update, Delete)
 * - Automatic implementation of common database operations
 * - Pagination and sorting support
 *
 * The generic types are:
 * - Cart: the entity type this repository manages
 * - Long: the type of the entity's primary key
 *
 * By extending JpaRepository, we automatically get methods like:
 * - save(Cart entity)
 * - findById(Long id)
 * - findAll()
 * - delete(Cart entity)
 * - deleteById(Long id)
 * and many more without writing any implementation
 */
public interface CartRepository extends JpaRepository<Cart, Long> {
    // Custom query methods can be added here if needed
    // Spring Data JPA will automatically implement them based on the method name
}
