package com.quantumvestiges.activity.dto;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class UpdateOrderActivityInputDTO {
    private Long orderId;
    private Long productId;
    private String action;
    private Integer quantity;
}
