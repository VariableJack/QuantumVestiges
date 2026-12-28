package com.quantumvestiges.activity.dto;

import java.util.List;
import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ThreadCommentActivityDTO {
    private Integer commentId;
    private Integer threadId;
    private String description;
    private String author;
    private Timestamp createTime;
}
