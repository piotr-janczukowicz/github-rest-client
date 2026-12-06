package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListPreReceiveHooksForOrgFilterBuilder {

    private GitHubDirection direction;
    private GitHubListPreReceiveHooksForOrgSort sort;

    private GitHubListPreReceiveHooksForOrgFilterBuilder() {}

    public static GitHubListPreReceiveHooksForOrgFilterBuilder builder() {
        return new GitHubListPreReceiveHooksForOrgFilterBuilder();
    }

    public static GitHubListPreReceiveHooksForOrgFilterBuilder builder(final GitHubListPreReceiveHooksForOrgFilter from) {
        return new GitHubListPreReceiveHooksForOrgFilterBuilder()
                .direction(from.direction())
                .sort(from.sort());
    }

    public GitHubListPreReceiveHooksForOrgFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPreReceiveHooksForOrgFilterBuilder sort(final GitHubListPreReceiveHooksForOrgSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPreReceiveHooksForOrgFilter build() {
        return new GitHubListPreReceiveHooksForOrgFilter(direction, sort);
    }
}
