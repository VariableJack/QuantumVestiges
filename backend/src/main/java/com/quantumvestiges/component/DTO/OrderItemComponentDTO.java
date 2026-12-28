package com.quantumvestiges.component.dto;

import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class OrderItemComponentDTO {
    private Long orderItemId;
    private Long orderId;
    private Long productId;
    private String productName;
    private String franchiseName;
    private Integer purchasePrice;
    private Integer quantity;
}
