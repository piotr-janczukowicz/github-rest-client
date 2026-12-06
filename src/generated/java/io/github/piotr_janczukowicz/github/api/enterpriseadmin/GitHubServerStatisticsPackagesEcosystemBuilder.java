package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsPackagesEcosystemBuilder {

    private GitHubServerStatisticsPackagesEcosystemName name;
    private GitHubServerStatisticsPackagesEcosystemEnabled enabled;
    private Integer publishedPackagesCount;
    private Integer privatePackagesCount;
    private Integer publicPackagesCount;
    private Integer internalPackagesCount;
    private Integer userPackagesCount;
    private Integer organizationPackagesCount;
    private Integer dailyDownloadCount;
    private Integer dailyUpdateCount;
    private Integer dailyDeleteCount;
    private Integer dailyCreateCount;

    private GitHubServerStatisticsPackagesEcosystemBuilder() {}

    public static GitHubServerStatisticsPackagesEcosystemBuilder builder() {
        return new GitHubServerStatisticsPackagesEcosystemBuilder();
    }

    public static GitHubServerStatisticsPackagesEcosystemBuilder builder(final GitHubServerStatisticsPackagesEcosystem from) {
        return new GitHubServerStatisticsPackagesEcosystemBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .publishedPackagesCount(from.publishedPackagesCount())
                .privatePackagesCount(from.privatePackagesCount())
                .publicPackagesCount(from.publicPackagesCount())
                .internalPackagesCount(from.internalPackagesCount())
                .userPackagesCount(from.userPackagesCount())
                .organizationPackagesCount(from.organizationPackagesCount())
                .dailyDownloadCount(from.dailyDownloadCount())
                .dailyUpdateCount(from.dailyUpdateCount())
                .dailyDeleteCount(from.dailyDeleteCount())
                .dailyCreateCount(from.dailyCreateCount());
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder name(final GitHubServerStatisticsPackagesEcosystemName name) {
        this.name = name;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder enabled(final GitHubServerStatisticsPackagesEcosystemEnabled enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder publishedPackagesCount(final Integer publishedPackagesCount) {
        this.publishedPackagesCount = publishedPackagesCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder privatePackagesCount(final Integer privatePackagesCount) {
        this.privatePackagesCount = privatePackagesCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder publicPackagesCount(final Integer publicPackagesCount) {
        this.publicPackagesCount = publicPackagesCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder internalPackagesCount(final Integer internalPackagesCount) {
        this.internalPackagesCount = internalPackagesCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder userPackagesCount(final Integer userPackagesCount) {
        this.userPackagesCount = userPackagesCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder organizationPackagesCount(final Integer organizationPackagesCount) {
        this.organizationPackagesCount = organizationPackagesCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder dailyDownloadCount(final Integer dailyDownloadCount) {
        this.dailyDownloadCount = dailyDownloadCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder dailyUpdateCount(final Integer dailyUpdateCount) {
        this.dailyUpdateCount = dailyUpdateCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder dailyDeleteCount(final Integer dailyDeleteCount) {
        this.dailyDeleteCount = dailyDeleteCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystemBuilder dailyCreateCount(final Integer dailyCreateCount) {
        this.dailyCreateCount = dailyCreateCount;
        return this;
    }

    public GitHubServerStatisticsPackagesEcosystem build() {
        return new GitHubServerStatisticsPackagesEcosystem(name, enabled, publishedPackagesCount, privatePackagesCount, publicPackagesCount, internalPackagesCount, userPackagesCount, organizationPackagesCount, dailyDownloadCount, dailyUpdateCount, dailyDeleteCount, dailyCreateCount);
    }
}
