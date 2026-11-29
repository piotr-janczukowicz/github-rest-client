package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestEventPullRequestRef(
        String ref,
        String sha,
        GitHubPullRequestEventPullRequestRepo repo,
        @Nullable String label,
        @Nullable GitHubSimpleUser user) {
    public GitHubPullRequestEventPullRequestRef {
        requireNonNull(ref, "ref");
        requireNonNull(sha, "sha");
        requireNonNull(repo, "repo");
    }
}
