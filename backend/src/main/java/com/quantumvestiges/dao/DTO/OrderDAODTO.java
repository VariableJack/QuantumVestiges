package com.quantumvestiges.dao.dto;

import java.util.List;
import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import com.quantumvestiges.dao.dto.OrderItemDAODTO;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDAODTO {
    private Long orderId;
    private String username;
    private String orderStatus;
    private Integer totalPurchasePrice;
    private Timestamp createTime;
    private Timestamp checkoutTime;
    private Timestamp refundTime;
    private List<OrderItemDAODTO> items;
}
