package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListMigrationsForOrgFilterBuilder {

    private List<GitHubMigrationExclude> exclude;

    private GitHubListMigrationsForOrgFilterBuilder() {}

    public static GitHubListMigrationsForOrgFilterBuilder builder() {
        return new GitHubListMigrationsForOrgFilterBuilder();
    }

    public static GitHubListMigrationsForOrgFilterBuilder builder(final GitHubListMigrationsForOrgFilter from) {
        return new GitHubListMigrationsForOrgFilterBuilder()
                .exclude(from.exclude());
    }

    public GitHubListMigrationsForOrgFilterBuilder exclude(final List<GitHubMigrationExclude> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubListMigrationsForOrgFilter build() {
        return new GitHubListMigrationsForOrgFilter(exclude);
    }
}
