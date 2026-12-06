package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubLiveMigrationListBuilder {

    private List<GitHubLiveMigrationListMigration> migrations;
    private int totalCount;
    private String nextCursor;

    private GitHubLiveMigrationListBuilder() {}

    public static GitHubLiveMigrationListBuilder builder() {
        return new GitHubLiveMigrationListBuilder();
    }

    public static GitHubLiveMigrationListBuilder builder(final GitHubLiveMigrationList from) {
        return new GitHubLiveMigrationListBuilder()
                .migrations(from.migrations())
                .totalCount(from.totalCount())
                .nextCursor(from.nextCursor());
    }

    public GitHubLiveMigrationListBuilder migrations(final List<GitHubLiveMigrationListMigration> migrations) {
        this.migrations = migrations;
        return this;
    }

    public GitHubLiveMigrationListBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubLiveMigrationListBuilder nextCursor(final String nextCursor) {
        this.nextCursor = nextCursor;
        return this;
    }

    public GitHubLiveMigrationList build() {
        return new GitHubLiveMigrationList(migrations, totalCount, nextCursor);
    }
}
