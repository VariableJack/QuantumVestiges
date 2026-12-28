package com.quantumvestiges.dao.dto;

import java.sql.Timestamp;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ThreadCommentDAODTO {
    private Integer commentId;
    private Integer threadId;
    private String description;
    private String author;
    private Timestamp createTime;
}
