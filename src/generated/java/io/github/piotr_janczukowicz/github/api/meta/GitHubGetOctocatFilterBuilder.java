package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOctocatFilterBuilder {

    private String s;

    private GitHubGetOctocatFilterBuilder() {}

    public static GitHubGetOctocatFilterBuilder builder() {
        return new GitHubGetOctocatFilterBuilder();
    }

    public static GitHubGetOctocatFilterBuilder builder(final GitHubGetOctocatFilter from) {
        return new GitHubGetOctocatFilterBuilder()
                .s(from.s());
    }

    public GitHubGetOctocatFilterBuilder s(final String s) {
        this.s = s;
        return this;
    }

    public GitHubGetOctocatFilter build() {
        return new GitHubGetOctocatFilter(s);
    }
}
