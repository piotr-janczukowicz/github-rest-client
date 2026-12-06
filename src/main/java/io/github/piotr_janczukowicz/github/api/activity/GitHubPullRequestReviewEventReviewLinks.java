package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPullRequestReviewEventReviewLinks(
        GitHubPullRequestReviewEventReviewLinksHtml html,
        GitHubPullRequestReviewEventReviewLinksPullRequest pullRequest) {
    public GitHubPullRequestReviewEventReviewLinks {
        requireNonNull(html, "html");
        requireNonNull(pullRequest, "pullRequest");
    }
}
