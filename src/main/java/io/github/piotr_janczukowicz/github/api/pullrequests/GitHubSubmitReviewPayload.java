package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSubmitReviewPayload(@Nullable String body, GitHubPullRequestReviewEvent event) {
    public GitHubSubmitReviewPayload {
        requireNonNull(event, "event");
    }
}
