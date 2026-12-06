package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheStorageLimitForRepositoryBuilder {

    private Integer maxCacheSizeGb;

    private GitHubActionsCacheStorageLimitForRepositoryBuilder() {}

    public static GitHubActionsCacheStorageLimitForRepositoryBuilder builder() {
        return new GitHubActionsCacheStorageLimitForRepositoryBuilder();
    }

    public static GitHubActionsCacheStorageLimitForRepositoryBuilder builder(final GitHubActionsCacheStorageLimitForRepository from) {
        return new GitHubActionsCacheStorageLimitForRepositoryBuilder()
                .maxCacheSizeGb(from.maxCacheSizeGb());
    }

    public GitHubActionsCacheStorageLimitForRepositoryBuilder maxCacheSizeGb(final Integer maxCacheSizeGb) {
        this.maxCacheSizeGb = maxCacheSizeGb;
        return this;
    }

    public GitHubActionsCacheStorageLimitForRepository build() {
        return new GitHubActionsCacheStorageLimitForRepository(maxCacheSizeGb);
    }
}
