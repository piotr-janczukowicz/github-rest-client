package io.github.piotr_janczukowicz.github.api.ratelimit;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRateLimitOverviewBuilder {

    private GitHubRateLimitResources resources;

    private GitHubRateLimitOverviewBuilder() {}

    public static GitHubRateLimitOverviewBuilder builder() {
        return new GitHubRateLimitOverviewBuilder();
    }

    public static GitHubRateLimitOverviewBuilder builder(final GitHubRateLimitOverview from) {
        return new GitHubRateLimitOverviewBuilder()
                .resources(from.resources());
    }

    public GitHubRateLimitOverviewBuilder resources(final GitHubRateLimitResources resources) {
        this.resources = resources;
        return this;
    }

    public GitHubRateLimitOverview build() {
        return new GitHubRateLimitOverview(resources);
    }
}
