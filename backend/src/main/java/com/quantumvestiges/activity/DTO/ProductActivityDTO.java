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
public class ProductActivityDTO {
    private Long productId;
    private String productName;
    private Long parentProductId;
    private String productType;
    private Long franchiseId;
    private String franchiseName;
    private String description;
    private String thumbnail;
	private String assets;
    private Timestamp releaseDate;
    private String owner;
    private String releaseState;
    private Integer price;
}
