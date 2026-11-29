package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubIssueCommentEvent(String action, GitHubIssue issue, GitHubIssueComment comment)
        implements GitHubEventPayload {
    public GitHubIssueCommentEvent {
        requireNonNull(action, "action");
        requireNonNull(issue, "issue");
        requireNonNull(comment, "comment");
    }
}
