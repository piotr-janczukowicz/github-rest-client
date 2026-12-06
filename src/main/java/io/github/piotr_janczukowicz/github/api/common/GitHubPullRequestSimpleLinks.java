package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPullRequestSimpleLinks(
        GitHubLink comments,
        GitHubLink commits,
        GitHubLink statuses,
        GitHubLink html,
        GitHubLink issue,
        GitHubLink reviewComments,
        GitHubLink reviewComment,
        GitHubLink self) {
    public GitHubPullRequestSimpleLinks {
        requireNonNull(comments, "comments");
        requireNonNull(commits, "commits");
        requireNonNull(statuses, "statuses");
        requireNonNull(html, "html");
        requireNonNull(issue, "issue");
        requireNonNull(reviewComments, "reviewComments");
        requireNonNull(reviewComment, "reviewComment");
        requireNonNull(self, "self");
    }
}
