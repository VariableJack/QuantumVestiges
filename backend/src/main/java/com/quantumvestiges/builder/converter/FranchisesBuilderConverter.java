package com.quantumvestiges.builder.converter;
import org.springframework.stereotype.Component;

import lombok.NonNull;

import com.quantumvestiges.component.dto.FranchiseComponentDTO;
import com.quantumvestiges.dao.dto.FranchiseDAODTO;

@Component
public class FranchisesBuilderConverter {
    public FranchiseDAODTO convertFranchiseComponentDTOToDAODTO(@NonNull FranchiseComponentDTO input) {
        return FranchiseDAODTO.builder()
            .franchiseName(input.getFranchiseName())
            .description(input.getDescription())
            .owner(input.getOwner())
            .build();
    }

    public FranchiseComponentDTO convertFranchiseDAODTOToComponentDTO(@NonNull FranchiseDAODTO input) {
        return FranchiseComponentDTO.builder()
            .franchiseId(input.getFranchiseId())
            .franchiseName(input.getFranchiseName())
            .description(input.getDescription())
            .createTime(input.getCreateTime())
            .owner(input.getOwner())
            .lastUpdateTime(input.getLastUpdateTime())
            .build();
    }
}