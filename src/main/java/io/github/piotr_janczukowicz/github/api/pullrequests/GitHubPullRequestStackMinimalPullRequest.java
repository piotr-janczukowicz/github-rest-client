package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubPullRequestStackMinimalPullRequest(
        int number,
        GitHubPullRequestStackState state,
        boolean draft,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        GitHubPullRequestStackMinimalPullRequestHead head) {
    public GitHubPullRequestStackMinimalPullRequest {
        requireNonNull(state, "state");
        requireNonNull(head, "head");
    }
}
