package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitHubPullRequestReviewEvent(
        String action, GitHubPullRequestReviewEventReview review, GitHubPullRequestEventPullRequest pullRequest)
        implements GitHubEventPayload {
    public GitHubPullRequestReviewEvent {
        requireNonNull(action, "action");
        requireNonNull(review, "review");
        requireNonNull(pullRequest, "pullRequest");
    }
}
