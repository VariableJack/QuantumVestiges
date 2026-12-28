package com.quantumvestiges.activity.converter;
import org.springframework.stereotype.Component;

import lombok.NonNull;

import com.quantumvestiges.activity.dto.FranchiseActivityDTO;
import com.quantumvestiges.component.dto.FranchiseComponentDTO;

@Component
public class FranchisesActivityConverter {
    public FranchiseComponentDTO convertFranchiseActivityDTOToComponentDTO(@NonNull FranchiseActivityDTO input) {
        return FranchiseComponentDTO.builder()
            .franchiseName(input.getFranchiseName())
            .description(input.getDescription())
            .owner(input.getOwner())
            .build();
    }

    public FranchiseActivityDTO convertFranchiseComponentDTOToActivityDTO(@NonNull FranchiseComponentDTO input) {
        return FranchiseActivityDTO.builder()
            .franchiseId(input.getFranchiseId())
            .franchiseName(input.getFranchiseName())
            .description(input.getDescription())
            .createTime(input.getCreateTime())
            .owner(input.getOwner())
            .lastUpdateTime(input.getLastUpdateTime())
            .build();
    }
}