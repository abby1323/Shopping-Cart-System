package com.demoproject.dreamshoppers.service.cart;

import com.demoproject.dreamshoppers.model.Cart;

import java.math.BigDecimal;

public interface ICartService {

    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);
}
