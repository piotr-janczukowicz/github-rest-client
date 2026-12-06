package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiffRangeFilterBuilder {

    private String name;

    private GitHubDiffRangeFilterBuilder() {}

    public static GitHubDiffRangeFilterBuilder builder() {
        return new GitHubDiffRangeFilterBuilder();
    }

    public static GitHubDiffRangeFilterBuilder builder(final GitHubDiffRangeFilter from) {
        return new GitHubDiffRangeFilterBuilder()
                .name(from.name());
    }

    public GitHubDiffRangeFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDiffRangeFilter build() {
        return new GitHubDiffRangeFilter(name);
    }
}
