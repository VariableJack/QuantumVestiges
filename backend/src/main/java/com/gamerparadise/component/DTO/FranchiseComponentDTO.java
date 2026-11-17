package com.gamerparadise.component.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class FranchiseComponentDTO {
    private Long franchiseId;
    private String franchiseName;
}
