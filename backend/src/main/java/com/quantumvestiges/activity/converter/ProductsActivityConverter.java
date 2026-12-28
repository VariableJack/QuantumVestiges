package com.quantumvestiges.activity.converter;
import org.springframework.stereotype.Component;

import lombok.NonNull;

import com.quantumvestiges.activity.dto.ProductActivityDTO;
import com.quantumvestiges.activity.dto.GetFileNamesForGameOutputActivityDTO;
import com.quantumvestiges.activity.dto.GetInstallerOutputActivityDTO;
import com.quantumvestiges.component.dto.ProductComponentDTO;
import com.quantumvestiges.component.dto.GetFileNamesForGameOutputComponentDTO;
import com.quantumvestiges.component.dto.GetInstallerOutputComponentDTO;

@Component
public class ProductsActivityConverter {
    public ProductActivityDTO convertProductComponentDTOToActivityDTO(@NonNull ProductComponentDTO input) {
        return ProductActivityDTO.builder()
            .productId(input.getProductId())
            .productName(input.getProductName())
            .parentProductId(input.getParentProductId())
            .productType(input.getProductType())
            .franchiseId(input.getFranchiseId())
            .franchiseName(input.getFranchiseName())
            .description(input.getDescription())
            .thumbnail(input.getThumbnail())
            .assets(input.getAssets())
            .releaseDate(input.getReleaseDate())
            .owner(input.getOwner())
            .releaseState(input.getReleaseState())
            .price(input.getPrice())
            .build();
    }

    public ProductComponentDTO convertProductActivityDTOToComponentDTO(@NonNull ProductActivityDTO input) {
        return ProductComponentDTO.builder()
            .productName(input.getProductName())
            .parentProductId(input.getParentProductId())
            .productType(input.getProductType())
            .franchiseId(input.getFranchiseId())
            .franchiseName(input.getFranchiseName())
            .description(input.getDescription())
            .thumbnail(input.getThumbnail())
            .assets(input.getAssets())
            .releaseDate(input.getReleaseDate())
            .owner(input.getOwner())
            .releaseState(input.getReleaseState())
            .price(input.getPrice())
            .build();
    }

    public GetFileNamesForGameOutputActivityDTO convertGetFileNamesForGameOutputActivityDTOToComponentDTO(@NonNull GetFileNamesForGameOutputComponentDTO input) {
        return GetFileNamesForGameOutputActivityDTO.builder()
            .fileNames(input.getFileNames())
            .build();
    }

    public GetInstallerOutputActivityDTO convertGetInstallerOutputComponentDTOToActivityDTO(@NonNull GetInstallerOutputComponentDTO input) {
        return GetInstallerOutputActivityDTO.builder()
            .installer(input.getInstaller())
            .build();
    }
}