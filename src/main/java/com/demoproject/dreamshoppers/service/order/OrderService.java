package com.demoproject.dreamshoppers.service.order;

import com.demoproject.dreamshoppers.dto.OrderDto;
import com.demoproject.dreamshoppers.enums.OrderStatus;
import com.demoproject.dreamshoppers.exceptions.ResourceNotFoundException;
import com.demoproject.dreamshoppers.model.Cart;
import com.demoproject.dreamshoppers.model.Order;
import com.demoproject.dreamshoppers.model.OrderItem;
import com.demoproject.dreamshoppers.model.Product;
import com.demoproject.dreamshoppers.repository.OrderRepository;
import com.demoproject.dreamshoppers.repository.ProductRepository;
import com.demoproject.dreamshoppers.service.cart.CartService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService{

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;
    private final ModelMapper modelMapper;

    @Override
    public Order placeOrder(Long userId) {
        Cart cart = cartService.getCartByUserId(userId);
        Order order = createOrder(cart);
        List<OrderItem> orderItems = createOrderItems(order,cart);

        order.setOrderItems(new HashSet<>(orderItems));
        order.setTotalAmount(calculateTotalAmount(orderItems));

        Order savedOrder = orderRepository.save(order);

        cartService.clearCart(cart.getId());

        return savedOrder;

    }

    @Override
    public Order getOrder(Long orderId) {
        return orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order Not Found"));
    }

    private BigDecimal calculateTotalAmount(List<OrderItem> orderItemsList){
        return orderItemsList.stream()
                .map(item ->
                        item.getPrice().multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO,BigDecimal::add);
    }

    private List<OrderItem> createOrderItems(Order order, Cart cart){
        return cart.getCartItems().stream()
                .map(cartItem -> {
                    Product product = cartItem.getProduct();
                    product.setInventory(product.getInventory()-cartItem.getQuantity());
                    productRepository.save(product);
                    return new OrderItem(
                            order,
                            product,
                            cartItem.getQuantity(),
                            cartItem.getUnitPrice()
                    );
                }).toList();
    }

    private Order createOrder(Cart cart){
        Order order = new Order();
        order.setUser(cart.getUser());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setDate(LocalDate.now());
        return order;
    }

    @Override
    public List<Order> getOrderByUserId(Long userId){
        return orderRepository.findByUserId(userId);
    }

    public OrderDto convertToDto(Order order){
        return modelMapper.map(order, OrderDto.class);
    }
}
