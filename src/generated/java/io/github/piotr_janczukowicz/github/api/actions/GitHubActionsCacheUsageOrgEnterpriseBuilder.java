package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheUsageOrgEnterpriseBuilder {

    private int totalActiveCachesCount;
    private long totalActiveCachesSizeInBytes;

    private GitHubActionsCacheUsageOrgEnterpriseBuilder() {}

    public static GitHubActionsCacheUsageOrgEnterpriseBuilder builder() {
        return new GitHubActionsCacheUsageOrgEnterpriseBuilder();
    }

    public static GitHubActionsCacheUsageOrgEnterpriseBuilder builder(final GitHubActionsCacheUsageOrgEnterprise from) {
        return new GitHubActionsCacheUsageOrgEnterpriseBuilder()
                .totalActiveCachesCount(from.totalActiveCachesCount())
                .totalActiveCachesSizeInBytes(from.totalActiveCachesSizeInBytes());
    }

    public GitHubActionsCacheUsageOrgEnterpriseBuilder totalActiveCachesCount(final int totalActiveCachesCount) {
        this.totalActiveCachesCount = totalActiveCachesCount;
        return this;
    }

    public GitHubActionsCacheUsageOrgEnterpriseBuilder totalActiveCachesSizeInBytes(final long totalActiveCachesSizeInBytes) {
        this.totalActiveCachesSizeInBytes = totalActiveCachesSizeInBytes;
        return this;
    }

    public GitHubActionsCacheUsageOrgEnterprise build() {
        return new GitHubActionsCacheUsageOrgEnterprise(totalActiveCachesCount, totalActiveCachesSizeInBytes);
    }
}
