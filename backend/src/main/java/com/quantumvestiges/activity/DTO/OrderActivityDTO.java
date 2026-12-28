package com.quantumvestiges.activity.dto;

import java.util.List;
import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;

import com.quantumvestiges.activity.dto.OrderItemActivityDTO;

@Builder
@Data
public class OrderActivityDTO {
    private Long orderId;
    private String username;
    private String orderStatus;
    private Integer totalPurchasePrice;
    private Timestamp createTime;
    private Timestamp checkoutTime;
    private Timestamp refundTime;
    private List<OrderItemActivityDTO> items;
}
