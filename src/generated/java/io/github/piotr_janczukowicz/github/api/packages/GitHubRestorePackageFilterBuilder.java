package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRestorePackageFilterBuilder {

    private String token;

    private GitHubRestorePackageFilterBuilder() {}

    public static GitHubRestorePackageFilterBuilder builder() {
        return new GitHubRestorePackageFilterBuilder();
    }

    public static GitHubRestorePackageFilterBuilder builder(final GitHubRestorePackageFilter from) {
        return new GitHubRestorePackageFilterBuilder()
                .token(from.token());
    }

    public GitHubRestorePackageFilterBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitHubRestorePackageFilter build() {
        return new GitHubRestorePackageFilter(token);
    }
}
