package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListPreReceiveEnvironmentsFilterBuilder {

    private GitHubDirection direction;
    private GitHubListPreReceiveEnvironmentsSort sort;

    private GitHubListPreReceiveEnvironmentsFilterBuilder() {}

    public static GitHubListPreReceiveEnvironmentsFilterBuilder builder() {
        return new GitHubListPreReceiveEnvironmentsFilterBuilder();
    }

    public static GitHubListPreReceiveEnvironmentsFilterBuilder builder(final GitHubListPreReceiveEnvironmentsFilter from) {
        return new GitHubListPreReceiveEnvironmentsFilterBuilder()
                .direction(from.direction())
                .sort(from.sort());
    }

    public GitHubListPreReceiveEnvironmentsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPreReceiveEnvironmentsFilterBuilder sort(final GitHubListPreReceiveEnvironmentsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPreReceiveEnvironmentsFilter build() {
        return new GitHubListPreReceiveEnvironmentsFilter(direction, sort);
    }
}
