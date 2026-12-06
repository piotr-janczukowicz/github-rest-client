package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheRetentionLimitForRepositoryBuilder {

    private Integer maxCacheRetentionDays;

    private GitHubActionsCacheRetentionLimitForRepositoryBuilder() {}

    public static GitHubActionsCacheRetentionLimitForRepositoryBuilder builder() {
        return new GitHubActionsCacheRetentionLimitForRepositoryBuilder();
    }

    public static GitHubActionsCacheRetentionLimitForRepositoryBuilder builder(final GitHubActionsCacheRetentionLimitForRepository from) {
        return new GitHubActionsCacheRetentionLimitForRepositoryBuilder()
                .maxCacheRetentionDays(from.maxCacheRetentionDays());
    }

    public GitHubActionsCacheRetentionLimitForRepositoryBuilder maxCacheRetentionDays(final Integer maxCacheRetentionDays) {
        this.maxCacheRetentionDays = maxCacheRetentionDays;
        return this;
    }

    public GitHubActionsCacheRetentionLimitForRepository build() {
        return new GitHubActionsCacheRetentionLimitForRepository(maxCacheRetentionDays);
    }
}
