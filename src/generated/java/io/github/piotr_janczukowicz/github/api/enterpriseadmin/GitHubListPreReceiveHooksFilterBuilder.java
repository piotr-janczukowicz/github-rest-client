package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListPreReceiveHooksFilterBuilder {

    private GitHubDirection direction;
    private GitHubListPreReceiveHooksSort sort;

    private GitHubListPreReceiveHooksFilterBuilder() {}

    public static GitHubListPreReceiveHooksFilterBuilder builder() {
        return new GitHubListPreReceiveHooksFilterBuilder();
    }

    public static GitHubListPreReceiveHooksFilterBuilder builder(final GitHubListPreReceiveHooksFilter from) {
        return new GitHubListPreReceiveHooksFilterBuilder()
                .direction(from.direction())
                .sort(from.sort());
    }

    public GitHubListPreReceiveHooksFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPreReceiveHooksFilterBuilder sort(final GitHubListPreReceiveHooksSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPreReceiveHooksFilter build() {
        return new GitHubListPreReceiveHooksFilter(direction, sort);
    }
}
