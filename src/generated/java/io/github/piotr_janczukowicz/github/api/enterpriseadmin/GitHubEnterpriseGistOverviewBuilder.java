package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseGistOverviewBuilder {

    private int totalGists;
    private int privateGists;
    private int publicGists;

    private GitHubEnterpriseGistOverviewBuilder() {}

    public static GitHubEnterpriseGistOverviewBuilder builder() {
        return new GitHubEnterpriseGistOverviewBuilder();
    }

    public static GitHubEnterpriseGistOverviewBuilder builder(final GitHubEnterpriseGistOverview from) {
        return new GitHubEnterpriseGistOverviewBuilder()
                .totalGists(from.totalGists())
                .privateGists(from.privateGists())
                .publicGists(from.publicGists());
    }

    public GitHubEnterpriseGistOverviewBuilder totalGists(final int totalGists) {
        this.totalGists = totalGists;
        return this;
    }

    public GitHubEnterpriseGistOverviewBuilder privateGists(final int privateGists) {
        this.privateGists = privateGists;
        return this;
    }

    public GitHubEnterpriseGistOverviewBuilder publicGists(final int publicGists) {
        this.publicGists = publicGists;
        return this;
    }

    public GitHubEnterpriseGistOverview build() {
        return new GitHubEnterpriseGistOverview(totalGists, privateGists, publicGists);
    }
}
