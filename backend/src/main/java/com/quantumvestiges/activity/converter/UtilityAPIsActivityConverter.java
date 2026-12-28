package com.quantumvestiges.activity.converter;
import org.springframework.stereotype.Component;

import lombok.NonNull;

import com.quantumvestiges.activity.dto.GeneratePresignedUrlsActivityDTO;
import com.quantumvestiges.activity.dto.GeneratePresignedUrlsOutputActivityDTO;
import com.quantumvestiges.component.dto.GeneratePresignedUrlsComponentDTO;
import com.quantumvestiges.component.dto.GeneratePresignedUrlsOutputComponentDTO;

@Component
public class UtilityAPIsActivityConverter {
    public GeneratePresignedUrlsComponentDTO convertGeneratePresignedUrlsActivityDTOToComponentDTO(
        @NonNull GeneratePresignedUrlsActivityDTO input,
        @NonNull String bucketName) {
        return GeneratePresignedUrlsComponentDTO.builder()
            .fileNames(input.getFileNames())
            .method(input.getMethod())
            .bucketName(bucketName)
            .build();
    }
    
    public GeneratePresignedUrlsOutputActivityDTO convertGeneratePresignedUrlsOutputComponentDTOToActivityDTO(
        @NonNull GeneratePresignedUrlsOutputComponentDTO input) {
        
        return GeneratePresignedUrlsOutputActivityDTO.builder()
            .presignedUrls(input.getPresignedUrls())
            .build();
    }
}