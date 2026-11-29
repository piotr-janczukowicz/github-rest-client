package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestReviewCommentEventCommentLinks(
        GitHubPullRequestReviewCommentEventCommentLinksHtml html,
        GitHubPullRequestReviewCommentEventCommentLinksPullRequest pullRequest,
        GitHubPullRequestReviewCommentEventCommentLinksSelf self) {
    public GitHubPullRequestReviewCommentEventCommentLinks {
        requireNonNull(html, "html");
        requireNonNull(pullRequest, "pullRequest");
        requireNonNull(self, "self");
    }
}
