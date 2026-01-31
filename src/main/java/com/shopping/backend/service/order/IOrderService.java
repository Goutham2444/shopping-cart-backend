package com.shopping.backend.service.order;

import com.shopping.backend.dto.OrderDto;
import com.shopping.backend.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);
    List<OrderDto> getUserOrders(Long userId);
}
