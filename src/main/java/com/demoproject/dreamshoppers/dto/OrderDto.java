package com.demoproject.dreamshoppers.dto;

import com.demoproject.dreamshoppers.enums.OrderStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.lang.classfile.constantpool.StringEntry;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class OrderDto {

    private Long id;
    private LocalDate date;
    private BigDecimal totalAmount;
    private String orderStatus;

    private List<OrderItemDto> orderDtos;
}
