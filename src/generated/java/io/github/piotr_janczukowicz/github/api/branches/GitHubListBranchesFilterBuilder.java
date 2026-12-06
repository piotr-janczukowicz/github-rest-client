package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListBranchesFilterBuilder {

    private Boolean isProtected;

    private GitHubListBranchesFilterBuilder() {}

    public static GitHubListBranchesFilterBuilder builder() {
        return new GitHubListBranchesFilterBuilder();
    }

    public static GitHubListBranchesFilterBuilder builder(final GitHubListBranchesFilter from) {
        return new GitHubListBranchesFilterBuilder()
                .isProtected(from.isProtected());
    }

    public GitHubListBranchesFilterBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubListBranchesFilter build() {
        return new GitHubListBranchesFilter(isProtected);
    }
}
