package com.demoproject.dreamshoppers.service.cartitem;

import com.demoproject.dreamshoppers.model.CartItem;

public interface ICartItemService {

    void addItemToCart(Long cartId, Long productId, int quantity);
    void removeItemFromCart(Long cartId,Long productId);
    void updateItemQuantity(Long cartId,Long productId, int quantity);
}
