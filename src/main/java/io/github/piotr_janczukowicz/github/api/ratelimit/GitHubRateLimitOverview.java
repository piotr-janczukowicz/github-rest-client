package io.github.piotr_janczukowicz.github.api.ratelimit;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRateLimitOverview(GitHubRateLimitResources resources) {
    public GitHubRateLimitOverview {
        requireNonNull(resources, "resources");
    }
}
