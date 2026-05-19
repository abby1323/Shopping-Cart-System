package com.demoproject.dreamshoppers.repository;

import com.demoproject.dreamshoppers.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    void deleteAllByCartId(Long id);
}
