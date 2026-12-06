package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationListFilterBuilder {

    private Integer pageSize;
    private GitHubLiveMigrationListStatus status;

    private GitHubLiveMigrationListFilterBuilder() {}

    public static GitHubLiveMigrationListFilterBuilder builder() {
        return new GitHubLiveMigrationListFilterBuilder();
    }

    public static GitHubLiveMigrationListFilterBuilder builder(final GitHubLiveMigrationListFilter from) {
        return new GitHubLiveMigrationListFilterBuilder()
                .pageSize(from.pageSize())
                .status(from.status());
    }

    public GitHubLiveMigrationListFilterBuilder pageSize(final Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public GitHubLiveMigrationListFilterBuilder status(final GitHubLiveMigrationListStatus status) {
        this.status = status;
        return this;
    }

    public GitHubLiveMigrationListFilter build() {
        return new GitHubLiveMigrationListFilter(pageSize, status);
    }
}
