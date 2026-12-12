package com.gamerparadise.dao.dto;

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
    private Timestamp lastUpdateTime;
}
