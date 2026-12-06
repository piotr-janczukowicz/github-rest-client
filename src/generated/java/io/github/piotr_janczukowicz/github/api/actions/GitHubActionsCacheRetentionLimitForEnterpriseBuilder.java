package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheRetentionLimitForEnterpriseBuilder {

    private Integer maxCacheRetentionDays;

    private GitHubActionsCacheRetentionLimitForEnterpriseBuilder() {}

    public static GitHubActionsCacheRetentionLimitForEnterpriseBuilder builder() {
        return new GitHubActionsCacheRetentionLimitForEnterpriseBuilder();
    }

    public static GitHubActionsCacheRetentionLimitForEnterpriseBuilder builder(final GitHubActionsCacheRetentionLimitForEnterprise from) {
        return new GitHubActionsCacheRetentionLimitForEnterpriseBuilder()
                .maxCacheRetentionDays(from.maxCacheRetentionDays());
    }

    public GitHubActionsCacheRetentionLimitForEnterpriseBuilder maxCacheRetentionDays(final Integer maxCacheRetentionDays) {
        this.maxCacheRetentionDays = maxCacheRetentionDays;
        return this;
    }

    public GitHubActionsCacheRetentionLimitForEnterprise build() {
        return new GitHubActionsCacheRetentionLimitForEnterprise(maxCacheRetentionDays);
    }
}
