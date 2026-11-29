package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubPullRequestReviewCommentEvent(
        String action,
        GitHubPullRequestEventPullRequest pullRequest,
        GitHubPullRequestReviewCommentEventComment comment)
        implements GitHubEventPayload {
    public GitHubPullRequestReviewCommentEvent {
        requireNonNull(action, "action");
        requireNonNull(pullRequest, "pullRequest");
        requireNonNull(comment, "comment");
    }
}
