package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestReviewCommentLinks(GitHubLink self, GitHubLink html, GitHubLink pullRequest) {
    public GitHubPullRequestReviewCommentLinks {
        requireNonNull(self, "self");
        requireNonNull(html, "html");
        requireNonNull(pullRequest, "pullRequest");
    }
}
