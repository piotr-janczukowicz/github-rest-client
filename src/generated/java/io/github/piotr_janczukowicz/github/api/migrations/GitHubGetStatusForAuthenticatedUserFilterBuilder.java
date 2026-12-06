package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetStatusForAuthenticatedUserFilterBuilder {

    private List<String> exclude;

    private GitHubGetStatusForAuthenticatedUserFilterBuilder() {}

    public static GitHubGetStatusForAuthenticatedUserFilterBuilder builder() {
        return new GitHubGetStatusForAuthenticatedUserFilterBuilder();
    }

    public static GitHubGetStatusForAuthenticatedUserFilterBuilder builder(final GitHubGetStatusForAuthenticatedUserFilter from) {
        return new GitHubGetStatusForAuthenticatedUserFilterBuilder()
                .exclude(from.exclude());
    }

    public GitHubGetStatusForAuthenticatedUserFilterBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubGetStatusForAuthenticatedUserFilter build() {
        return new GitHubGetStatusForAuthenticatedUserFilter(exclude);
    }
}
