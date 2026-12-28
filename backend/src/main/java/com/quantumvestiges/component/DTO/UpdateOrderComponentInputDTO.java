package com.quantumvestiges.component.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UpdateOrderComponentInputDTO {
    private Long orderId;
    private Long productId;
    private String action;
    private Integer quantity;
}
