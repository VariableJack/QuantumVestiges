package com.quantumvestiges.builder.converter;
import org.springframework.stereotype.Component;

import lombok.NonNull;

import com.quantumvestiges.component.dto.ThreadComponentDTO;
import com.quantumvestiges.component.dto.ThreadCommentComponentDTO;
import com.quantumvestiges.dao.dto.ThreadDAODTO;
import com.quantumvestiges.dao.dto.ThreadCommentDAODTO;

@Component
public class DiscussionsBuilderConverter {
    public ThreadDAODTO convertThreadComponentDTOToDAODTO(@NonNull ThreadComponentDTO input) {
        return ThreadDAODTO.builder()
            .title(input.getTitle())
            .description(input.getDescription())
            .author(input.getAuthor())
            .build();
    }

    public ThreadComponentDTO convertThreadDAODTOToComponentDTO(@NonNull ThreadDAODTO input) {
        return ThreadComponentDTO.builder()
            .threadId(input.getThreadId())
            .title(input.getTitle())
            .description(input.getDescription())
            .author(input.getAuthor())
            .createTime(input.getCreateTime())
            .lastUpdateTime(input.getLastUpdateTime())
            .lastUpdateBy(input.getLastUpdateBy())
            .status(input.getStatus())
            .comments(input
                .getComments()
                .stream()
                .map((comment) -> this.convertThreadCommentDAODTOToComponentDTO(comment))
                .toList())
            .build();
    }

    public ThreadCommentComponentDTO convertThreadCommentDAODTOToComponentDTO(@NonNull ThreadCommentDAODTO input) {
        return ThreadCommentComponentDTO.builder()
            .commentId(input.getCommentId())
            .threadId(input.getThreadId())
            .description(input.getDescription())
            .author(input.getAuthor())
            .createTime(input.getCreateTime())
            .build();
    }

    public ThreadCommentDAODTO convertThreadCommentComponentDTOToDAODTO(@NonNull ThreadCommentComponentDTO input) {
        return ThreadCommentDAODTO.builder()
            .threadId(input.getThreadId())
            .description(input.getDescription())
            .author(input.getAuthor())
            .build();
    }
}