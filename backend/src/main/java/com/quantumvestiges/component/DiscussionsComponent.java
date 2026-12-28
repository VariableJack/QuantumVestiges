package com.quantumvestiges.component;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import lombok.NonNull;
import java.util.List;
import java.util.Objects;
import java.sql.Timestamp;
import java.time.Instant;

import com.quantumvestiges.builder.DiscussionsBuilder;
import com.quantumvestiges.component.dto.ThreadComponentDTO;
import com.quantumvestiges.component.dto.ThreadCommentComponentDTO;
import com.quantumvestiges.shared.Constants;
import com.quantumvestiges.shared.Utility;

@Component
public class DiscussionsComponent {
    @Autowired
    private DiscussionsBuilder discussionsBuilder;
    private static final Logger logger = LogManager.getLogger(DiscussionsComponent.class);

    public List<ThreadComponentDTO> getSupportRequests(@NonNull String username) {
        return discussionsBuilder.getSupportRequests(username);
    }

    public ThreadComponentDTO getDetailedSupportRequest(@NonNull String username, @NonNull List<String> groups, @NonNull Integer threadId) {
        final ThreadComponentDTO thread = discussionsBuilder.getDetailedSupportRequest(threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Support request {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Support request at id %s does not exist", threadId));
        }
        if (Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM)
             || thread.getAuthor().equals(username)) {
            return thread;
        }
        logger.warn("User {} cannot access this support request", username);
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to view this support request");
    }

    public ThreadComponentDTO createSupportRequest(@NonNull ThreadComponentDTO thread) {
        return discussionsBuilder.createSupportRequest(thread);
    }

    public ThreadCommentComponentDTO addSupportRequestComment(@NonNull ThreadCommentComponentDTO comment, @NonNull String username, @NonNull List<String> groups) {
        final Integer threadId = comment.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedSupportRequest(comment.getAuthor(), groups, threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Support request {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Support request at id %s does not exist", threadId));
        }
        if (Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM) ||  thread.getAuthor().equals(username)) {
            return discussionsBuilder.addSupportRequestComment(comment);
        }
        logger.warn("User {} cannot add a comment to this support request", username);
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to add a comment to this support request");
    }

    public ThreadCommentComponentDTO closeSupportRequest(@NonNull ThreadCommentComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final Integer threadId = input.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedSupportRequest(input.getAuthor(), groups, threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Support request {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Support request at id %s does not exist", threadId));
        }
        if (!Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM) && !thread.getAuthor().equals(username)) {
            logger.warn("User {} cannot close this support request", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to close this support request");
        }
        if (thread.getStatus().equals(Constants.CLOSED_STATUS)) {
            logger.warn("Support request {} is already closed", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Support request at id %s is already closed", threadId));
        }
        discussionsBuilder.closeSupportRequest(input);
        if (!input.getDescription().trim().isEmpty())
            return discussionsBuilder.addSupportRequestComment(input);
        return ThreadCommentComponentDTO.builder().build();
    }

    public ThreadCommentComponentDTO reopenSupportRequest(@NonNull ThreadCommentComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final Integer threadId = input.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedSupportRequest(input.getAuthor(), groups, threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Support request {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Support request at id %s does not exist", threadId));
        }
        if (!Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM) && !thread.getAuthor().equals(username)) {
            logger.warn("User {} cannot re-open this support request", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to re-open this support request");
        }
        if (thread.getStatus().equals(Constants.OPEN_STATUS)) {
            logger.warn("Support request {} is already open", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Support request at id %s is already open", threadId));
        }
        final Instant cutoffTime = Instant.now().minusSeconds(Constants.SECONDS_IN_WEEK);
        if (thread.getLastUpdateTime().before(Timestamp.from(cutoffTime))) {
            logger.warn("Bug Report {} has been closed for over a week and cannot be re-opened", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Bug Report {} has been closed for over a week and cannot be re-opened", threadId));
        }
        discussionsBuilder.reopenSupportRequest(input);
        if (!input.getDescription().trim().isEmpty())
            return discussionsBuilder.addSupportRequestComment(input);
        return ThreadCommentComponentDTO.builder().build();
    }

    public List<ThreadComponentDTO> getDiscussions() {
        return discussionsBuilder.getDiscussions();
    }

    public ThreadComponentDTO getDetailedDiscussion(@NonNull Integer threadId) {
        final ThreadComponentDTO thread = discussionsBuilder.getDetailedDiscussion(threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Discussion thread {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Discussion thread at id %s does not exist", threadId));
        }
        return thread;
    }

    public ThreadComponentDTO createDiscussion(@NonNull ThreadComponentDTO thread) {
        return discussionsBuilder.createDiscussion(thread);
    }

    public ThreadCommentComponentDTO addDiscussionComment(@NonNull ThreadCommentComponentDTO comment) {
        final ThreadComponentDTO thread = this.getDetailedDiscussion(comment.getThreadId());
        final Integer threadId = thread.getThreadId();
        if (thread.getStatus().equals(Constants.CLOSED_STATUS)) {
            logger.warn("Discussion thread {} is closed, so no further comments can be made.", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Discussion thread at id %s is closed, so no further comments can be made.", threadId));
        }
        return discussionsBuilder.addDiscussionComment(comment);
    }

    public ThreadCommentComponentDTO closeDiscussion(@NonNull ThreadCommentComponentDTO input, @NonNull List<String> groups) {
        final Integer threadId = input.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedDiscussion(threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Discussion thread {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Discussion thread at id %s does not exist", threadId));
        }
        if (thread.getStatus().equals(Constants.CLOSED_STATUS)) {
            logger.warn("Discussion {} is already closed", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Discussion at id %s is already closed", threadId));
        }
        if (!Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM)) {
            logger.warn("User {} cannot close this discussion, only administrators can close it", input.getAuthor());
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to close this discussion");
        }
        discussionsBuilder.closeDiscussion(input);
        if (!input.getDescription().trim().isEmpty())
            return discussionsBuilder.addDiscussionComment(input);
        return ThreadCommentComponentDTO.builder().build();
    }

    public List<ThreadComponentDTO> getBugReports() {
        return discussionsBuilder.getBugReports();
    }

    public ThreadComponentDTO getDetailedBugReport(@NonNull Integer threadId) {
        final ThreadComponentDTO thread = discussionsBuilder.getDetailedBugReport(threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Bug report {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Bug report at id %s does not exist", threadId));
        }
        return thread;
    }

    public ThreadComponentDTO createBugReport(@NonNull ThreadComponentDTO thread) {
        return discussionsBuilder.createBugReport(thread);
    }

    public ThreadCommentComponentDTO addBugReportComment(@NonNull ThreadCommentComponentDTO comment) {
        final Integer threadId = comment.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedBugReport(comment.getThreadId());
        if (Objects.isNull(thread)) {
            logger.warn("Bug Report {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Bug Report at id %s does not exist", threadId));
        }
        return discussionsBuilder.addBugReportComment(comment);
    }

    public ThreadCommentComponentDTO closeBugReport(@NonNull ThreadCommentComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final Integer threadId = input.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedBugReport(threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Bug Report {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Bug Report at id %s does not exist", threadId));
        }
        if (!Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM) && !thread.getAuthor().equals(username)) {
            logger.warn("User {} cannot close this bug report", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to close this bug report");
        }
        if (thread.getStatus().equals(Constants.CLOSED_STATUS)) {
            logger.warn("Bug Report {} is already closed", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Bug Report at id %s is already closed", threadId));
        }
        discussionsBuilder.closeBugReport(input);
        if (!input.getDescription().trim().isEmpty())
            return discussionsBuilder.addBugReportComment(input);
        return ThreadCommentComponentDTO.builder().build();
    }

    public ThreadCommentComponentDTO reopenBugReport(@NonNull ThreadCommentComponentDTO input, @NonNull String username, @NonNull List<String> groups) {
        final Integer threadId = input.getThreadId();
        final ThreadComponentDTO thread = this.getDetailedBugReport(threadId);
        if (Objects.isNull(thread)) {
            logger.warn("Bug Report {} does not exist", threadId);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("Bug Report at id %s does not exist", threadId));
        }
        if (!Utility.listContainSharedElement(groups, Constants.MODERATION_TEAM) && !thread.getAuthor().equals(username)) {
            logger.warn("User {} cannot re-open this bug report", username);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not permitted to re-open this bug report");
        }
        if (thread.getStatus().equals(Constants.OPEN_STATUS)) {
            logger.warn("Bug Report {} is already open", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Bug Report at id %s is already open", threadId));
        }
        final Instant cutoffTime = Instant.now().minusSeconds(Constants.SECONDS_IN_WEEK);
        if (thread.getLastUpdateTime().before(Timestamp.from(cutoffTime))) {
            logger.warn("Bug Report {} has been closed for over a week and cannot be re-opened", threadId);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, String.format("Bug Report {} has been closed for over a week and cannot be re-opened", threadId));
        }
        discussionsBuilder.reopenBugReport(input);
        if (!input.getDescription().trim().isEmpty())
            return discussionsBuilder.addBugReportComment(input);
        return ThreadCommentComponentDTO.builder().build();
    }
}