package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheUsagePolicyForRepositoryBuilder {

    private int repoCacheSizeLimitInGb;

    private GitHubActionsCacheUsagePolicyForRepositoryBuilder() {}

    public static GitHubActionsCacheUsagePolicyForRepositoryBuilder builder() {
        return new GitHubActionsCacheUsagePolicyForRepositoryBuilder();
    }

    public static GitHubActionsCacheUsagePolicyForRepositoryBuilder builder(final GitHubActionsCacheUsagePolicyForRepository from) {
        return new GitHubActionsCacheUsagePolicyForRepositoryBuilder()
                .repoCacheSizeLimitInGb(from.repoCacheSizeLimitInGb());
    }

    public GitHubActionsCacheUsagePolicyForRepositoryBuilder repoCacheSizeLimitInGb(final int repoCacheSizeLimitInGb) {
        this.repoCacheSizeLimitInGb = repoCacheSizeLimitInGb;
        return this;
    }

    public GitHubActionsCacheUsagePolicyForRepository build() {
        return new GitHubActionsCacheUsagePolicyForRepository(repoCacheSizeLimitInGb);
    }
}
