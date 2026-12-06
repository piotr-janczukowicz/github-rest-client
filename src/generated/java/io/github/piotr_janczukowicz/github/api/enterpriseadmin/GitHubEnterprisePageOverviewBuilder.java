package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterprisePageOverviewBuilder {

    private int totalPages;

    private GitHubEnterprisePageOverviewBuilder() {}

    public static GitHubEnterprisePageOverviewBuilder builder() {
        return new GitHubEnterprisePageOverviewBuilder();
    }

    public static GitHubEnterprisePageOverviewBuilder builder(final GitHubEnterprisePageOverview from) {
        return new GitHubEnterprisePageOverviewBuilder()
                .totalPages(from.totalPages());
    }

    public GitHubEnterprisePageOverviewBuilder totalPages(final int totalPages) {
        this.totalPages = totalPages;
        return this;
    }

    public GitHubEnterprisePageOverview build() {
        return new GitHubEnterprisePageOverview(totalPages);
    }
}
