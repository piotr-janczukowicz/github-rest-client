package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetClonesFilterBuilder {

    private GitHubTrafficPer per;

    private GitHubGetClonesFilterBuilder() {}

    public static GitHubGetClonesFilterBuilder builder() {
        return new GitHubGetClonesFilterBuilder();
    }

    public static GitHubGetClonesFilterBuilder builder(final GitHubGetClonesFilter from) {
        return new GitHubGetClonesFilterBuilder()
                .per(from.per());
    }

    public GitHubGetClonesFilterBuilder per(final GitHubTrafficPer per) {
        this.per = per;
        return this;
    }

    public GitHubGetClonesFilter build() {
        return new GitHubGetClonesFilter(per);
    }
}
