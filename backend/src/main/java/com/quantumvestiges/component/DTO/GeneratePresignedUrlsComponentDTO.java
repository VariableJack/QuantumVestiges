package com.quantumvestiges.component.dto;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class GeneratePresignedUrlsComponentDTO {
    private List<String> fileNames;
    private String method;
    private String bucketName;
}