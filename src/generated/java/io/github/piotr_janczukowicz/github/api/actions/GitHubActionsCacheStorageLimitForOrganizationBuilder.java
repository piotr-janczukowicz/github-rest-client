package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheStorageLimitForOrganizationBuilder {

    private Integer maxCacheSizeGb;

    private GitHubActionsCacheStorageLimitForOrganizationBuilder() {}

    public static GitHubActionsCacheStorageLimitForOrganizationBuilder builder() {
        return new GitHubActionsCacheStorageLimitForOrganizationBuilder();
    }

    public static GitHubActionsCacheStorageLimitForOrganizationBuilder builder(final GitHubActionsCacheStorageLimitForOrganization from) {
        return new GitHubActionsCacheStorageLimitForOrganizationBuilder()
                .maxCacheSizeGb(from.maxCacheSizeGb());
    }

    public GitHubActionsCacheStorageLimitForOrganizationBuilder maxCacheSizeGb(final Integer maxCacheSizeGb) {
        this.maxCacheSizeGb = maxCacheSizeGb;
        return this;
    }

    public GitHubActionsCacheStorageLimitForOrganization build() {
        return new GitHubActionsCacheStorageLimitForOrganization(maxCacheSizeGb);
    }
}
