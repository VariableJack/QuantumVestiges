package com.quantumvestiges.dao.dto;

import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;

@Builder
@Data
public class FranchiseDAODTO {
    private Long franchiseId;
    private String franchiseName;
    private String description;
    private Timestamp createTime;
    private String owner;
    private Timestamp lastUpdateTime;
}
