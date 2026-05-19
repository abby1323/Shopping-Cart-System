package com.demoproject.dreamshoppers.service.cartitem;


import com.demoproject.dreamshoppers.exceptions.ResourceNotFoundException;
import com.demoproject.dreamshoppers.model.Cart;
import com.demoproject.dreamshoppers.model.CartItem;
import com.demoproject.dreamshoppers.model.Product;
import com.demoproject.dreamshoppers.repository.CartItemRepository;
import com.demoproject.dreamshoppers.repository.CartRepository;
import com.demoproject.dreamshoppers.service.cart.ICartService;
import com.demoproject.dreamshoppers.service.product.IProductService;
import com.demoproject.dreamshoppers.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartItemService implements ICartItemService{

    private final CartItemRepository cartItemRepository;
    private final IProductService productService;
    private final ICartService cartService;
    private final CartRepository cartRepository;

    @Override
    public void addItemToCart(Long cartId, Long productId, int quantity) {
        Cart cart = cartService.getCart(cartId);
        Product product = productService.getProductById(productId);
        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(new CartItem());
        if (cartItem.getId()==null){
            cartItem.setProduct(product);
            cartItem.setCart(cart);
            cartItem.setQuantity(quantity);
            cartItem.setUnitPrice(product.getPrice());
        }else {
            cartItem.setQuantity(cartItem.getQuantity()+quantity);
        }
        cartItem.setTotalPrice();
        cart.addItem(cartItem);
        cartItemRepository.save(cartItem);
        cartRepository.save(cart);
    }

    @Override
    public void removeItemFromCart(Long cartId, Long productId) {
        Cart cart = cartService.getCart(cartId);
        CartItem cartItemToRemove = getCartItem(cartId,productId);
        cart.removeItem(cartItemToRemove);
        cartRepository.save(cart);
    }

    @Override
    public void updateItemQuantity(Long cartId, Long productId, int quantity) {
        Cart cart = cartService.getCart(cartId);
        cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .ifPresent(item -> {
                    item.setUnitPrice(item.getProduct().getPrice());
                    item.setQuantity(quantity);
                    item.setTotalPrice();
                });
        BigDecimal totalAmount = cart.getTotalAmount();
        cart.setTotalAmount(totalAmount);
        cartRepository.save(cart);


        }

        public CartItem getCartItem(Long cartId, Long productId){
            Cart cart = cartService.getCart(cartId);
            return cart.getCartItems().stream()
                    .filter(item -> item.getProduct().getId().equals(productId))
                    .findAny()
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        }



}
