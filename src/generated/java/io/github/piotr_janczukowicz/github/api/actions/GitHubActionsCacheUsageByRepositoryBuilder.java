package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheUsageByRepositoryBuilder {

    private String fullName;
    private long activeCachesSizeInBytes;
    private int activeCachesCount;

    private GitHubActionsCacheUsageByRepositoryBuilder() {}

    public static GitHubActionsCacheUsageByRepositoryBuilder builder() {
        return new GitHubActionsCacheUsageByRepositoryBuilder();
    }

    public static GitHubActionsCacheUsageByRepositoryBuilder builder(final GitHubActionsCacheUsageByRepository from) {
        return new GitHubActionsCacheUsageByRepositoryBuilder()
                .fullName(from.fullName())
                .activeCachesSizeInBytes(from.activeCachesSizeInBytes())
                .activeCachesCount(from.activeCachesCount());
    }

    public GitHubActionsCacheUsageByRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubActionsCacheUsageByRepositoryBuilder activeCachesSizeInBytes(final long activeCachesSizeInBytes) {
        this.activeCachesSizeInBytes = activeCachesSizeInBytes;
        return this;
    }

    public GitHubActionsCacheUsageByRepositoryBuilder activeCachesCount(final int activeCachesCount) {
        this.activeCachesCount = activeCachesCount;
        return this;
    }

    public GitHubActionsCacheUsageByRepository build() {
        return new GitHubActionsCacheUsageByRepository(fullName, activeCachesSizeInBytes, activeCachesCount);
    }
}
