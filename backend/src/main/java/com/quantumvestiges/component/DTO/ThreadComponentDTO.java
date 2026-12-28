package com.quantumvestiges.component.dto;

import java.util.List;
import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;

import com.quantumvestiges.component.dto.ThreadCommentComponentDTO;

@Builder
@Data
public class ThreadComponentDTO {
    private Integer threadId;
    private String title;
    private String description;
    private String author;
    private Timestamp createTime;
    private Timestamp lastUpdateTime;
    private String lastUpdateBy;
    private String status;
    private List<ThreadCommentComponentDTO> comments;
}
