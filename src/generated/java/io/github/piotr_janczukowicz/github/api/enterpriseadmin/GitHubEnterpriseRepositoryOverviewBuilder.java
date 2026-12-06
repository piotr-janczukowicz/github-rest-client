package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseRepositoryOverviewBuilder {

    private int totalRepos;
    private int rootRepos;
    private int forkRepos;
    private int orgRepos;
    private int totalPushes;
    private int totalWikis;

    private GitHubEnterpriseRepositoryOverviewBuilder() {}

    public static GitHubEnterpriseRepositoryOverviewBuilder builder() {
        return new GitHubEnterpriseRepositoryOverviewBuilder();
    }

    public static GitHubEnterpriseRepositoryOverviewBuilder builder(final GitHubEnterpriseRepositoryOverview from) {
        return new GitHubEnterpriseRepositoryOverviewBuilder()
                .totalRepos(from.totalRepos())
                .rootRepos(from.rootRepos())
                .forkRepos(from.forkRepos())
                .orgRepos(from.orgRepos())
                .totalPushes(from.totalPushes())
                .totalWikis(from.totalWikis());
    }

    public GitHubEnterpriseRepositoryOverviewBuilder totalRepos(final int totalRepos) {
        this.totalRepos = totalRepos;
        return this;
    }

    public GitHubEnterpriseRepositoryOverviewBuilder rootRepos(final int rootRepos) {
        this.rootRepos = rootRepos;
        return this;
    }

    public GitHubEnterpriseRepositoryOverviewBuilder forkRepos(final int forkRepos) {
        this.forkRepos = forkRepos;
        return this;
    }

    public GitHubEnterpriseRepositoryOverviewBuilder orgRepos(final int orgRepos) {
        this.orgRepos = orgRepos;
        return this;
    }

    public GitHubEnterpriseRepositoryOverviewBuilder totalPushes(final int totalPushes) {
        this.totalPushes = totalPushes;
        return this;
    }

    public GitHubEnterpriseRepositoryOverviewBuilder totalWikis(final int totalWikis) {
        this.totalWikis = totalWikis;
        return this;
    }

    public GitHubEnterpriseRepositoryOverview build() {
        return new GitHubEnterpriseRepositoryOverview(totalRepos, rootRepos, forkRepos, orgRepos, totalPushes, totalWikis);
    }
}
