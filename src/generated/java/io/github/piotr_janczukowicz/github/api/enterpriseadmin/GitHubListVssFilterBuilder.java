package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListVssFilterBuilder {

    private Boolean isUnmatchedOnly;

    private GitHubListVssFilterBuilder() {}

    public static GitHubListVssFilterBuilder builder() {
        return new GitHubListVssFilterBuilder();
    }

    public static GitHubListVssFilterBuilder builder(final GitHubListVssFilter from) {
        return new GitHubListVssFilterBuilder()
                .isUnmatchedOnly(from.isUnmatchedOnly());
    }

    public GitHubListVssFilterBuilder isUnmatchedOnly(final Boolean isUnmatchedOnly) {
        this.isUnmatchedOnly = isUnmatchedOnly;
        return this;
    }

    public GitHubListVssFilter build() {
        return new GitHubListVssFilter(isUnmatchedOnly);
    }
}
