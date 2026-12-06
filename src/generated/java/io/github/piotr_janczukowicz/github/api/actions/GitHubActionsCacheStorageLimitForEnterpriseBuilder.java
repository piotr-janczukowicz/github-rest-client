package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheStorageLimitForEnterpriseBuilder {

    private Integer maxCacheSizeGb;

    private GitHubActionsCacheStorageLimitForEnterpriseBuilder() {}

    public static GitHubActionsCacheStorageLimitForEnterpriseBuilder builder() {
        return new GitHubActionsCacheStorageLimitForEnterpriseBuilder();
    }

    public static GitHubActionsCacheStorageLimitForEnterpriseBuilder builder(final GitHubActionsCacheStorageLimitForEnterprise from) {
        return new GitHubActionsCacheStorageLimitForEnterpriseBuilder()
                .maxCacheSizeGb(from.maxCacheSizeGb());
    }

    public GitHubActionsCacheStorageLimitForEnterpriseBuilder maxCacheSizeGb(final Integer maxCacheSizeGb) {
        this.maxCacheSizeGb = maxCacheSizeGb;
        return this;
    }

    public GitHubActionsCacheStorageLimitForEnterprise build() {
        return new GitHubActionsCacheStorageLimitForEnterprise(maxCacheSizeGb);
    }
}
