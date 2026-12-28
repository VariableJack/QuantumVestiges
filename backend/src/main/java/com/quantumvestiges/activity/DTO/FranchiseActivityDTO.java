package com.quantumvestiges.activity.dto;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class FranchiseActivityDTO {
    private Long franchiseId;
    private String franchiseName;
    private String description;
    private Timestamp createTime;
    private String owner;
    private Timestamp lastUpdateTime;
}
