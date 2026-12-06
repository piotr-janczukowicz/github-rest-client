package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheRetentionLimitForOrganizationBuilder {

    private Integer maxCacheRetentionDays;

    private GitHubActionsCacheRetentionLimitForOrganizationBuilder() {}

    public static GitHubActionsCacheRetentionLimitForOrganizationBuilder builder() {
        return new GitHubActionsCacheRetentionLimitForOrganizationBuilder();
    }

    public static GitHubActionsCacheRetentionLimitForOrganizationBuilder builder(final GitHubActionsCacheRetentionLimitForOrganization from) {
        return new GitHubActionsCacheRetentionLimitForOrganizationBuilder()
                .maxCacheRetentionDays(from.maxCacheRetentionDays());
    }

    public GitHubActionsCacheRetentionLimitForOrganizationBuilder maxCacheRetentionDays(final Integer maxCacheRetentionDays) {
        this.maxCacheRetentionDays = maxCacheRetentionDays;
        return this;
    }

    public GitHubActionsCacheRetentionLimitForOrganization build() {
        return new GitHubActionsCacheRetentionLimitForOrganization(maxCacheRetentionDays);
    }
}
