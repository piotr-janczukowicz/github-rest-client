package io.github.piotr_janczukowicz.github.api.ratelimit;

public final class RateLimitCatalogFixtures {

    private RateLimitCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubRateLimit rateLimit() {
        return GitHubRateLimitBuilder.builder()
                .limit(1)
                .remaining(1)
                .reset(3_000_000_000L)
                .used(1)
                .build();
    }

    public static GitHubRateLimitOverview rateLimitOverview() {
        return GitHubRateLimitOverviewBuilder.builder()
                .resources(rateLimitResources())
                .build();
    }

    public static GitHubRateLimitResources rateLimitResources() {
        return GitHubRateLimitResourcesBuilder.builder()
                .core(rateLimit())
                .graphql(rateLimit())
                .search(rateLimit())
                .codeSearch(rateLimit())
                .sourceImport(rateLimit())
                .integrationManifest(rateLimit())
                .actionsRunnerRegistration(rateLimit())
                .scim(rateLimit())
                .dependencySnapshots(rateLimit())
                .dependencySbom(rateLimit())
                .codeScanningAutofix(rateLimit())
                .copilotUsageRecords(rateLimit())
                .build();
    }
}
