package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOverviewPagesBuilder {

    private int totalPages;

    private GitHubEnterpriseOverviewPagesBuilder() {}

    public static GitHubEnterpriseOverviewPagesBuilder builder() {
        return new GitHubEnterpriseOverviewPagesBuilder();
    }

    public static GitHubEnterpriseOverviewPagesBuilder builder(final GitHubEnterpriseOverviewPages from) {
        return new GitHubEnterpriseOverviewPagesBuilder()
                .totalPages(from.totalPages());
    }

    public GitHubEnterpriseOverviewPagesBuilder totalPages(final int totalPages) {
        this.totalPages = totalPages;
        return this;
    }

    public GitHubEnterpriseOverviewPages build() {
        return new GitHubEnterpriseOverviewPages(totalPages);
    }
}
