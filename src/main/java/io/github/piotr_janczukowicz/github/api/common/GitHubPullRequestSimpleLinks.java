package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestSimpleLinks(
        GitHubLink comments,
        GitHubLink commits,
        GitHubLink statuses,
        GitHubLink html,
        GitHubLink issue,
        GitHubLink reviewComments,
        GitHubLink reviewComment,
        @JsonProperty("self") GitHubLink selfLink) {
    public GitHubPullRequestSimpleLinks {
        requireNonNull(comments, "comments");
        requireNonNull(commits, "commits");
        requireNonNull(statuses, "statuses");
        requireNonNull(html, "html");
        requireNonNull(issue, "issue");
        requireNonNull(reviewComments, "reviewComments");
        requireNonNull(reviewComment, "reviewComment");
        requireNonNull(selfLink, "selfLink");
    }
}
