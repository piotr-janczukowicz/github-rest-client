package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListFindingsForRepoFilterBuilder {

    private GitHubDirection direction;
    private GitHubListFindingsForRepoState state;

    private GitHubListFindingsForRepoFilterBuilder() {}

    public static GitHubListFindingsForRepoFilterBuilder builder() {
        return new GitHubListFindingsForRepoFilterBuilder();
    }

    public static GitHubListFindingsForRepoFilterBuilder builder(final GitHubListFindingsForRepoFilter from) {
        return new GitHubListFindingsForRepoFilterBuilder()
                .direction(from.direction())
                .state(from.state());
    }

    public GitHubListFindingsForRepoFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListFindingsForRepoFilterBuilder state(final GitHubListFindingsForRepoState state) {
        this.state = state;
        return this;
    }

    public GitHubListFindingsForRepoFilter build() {
        return new GitHubListFindingsForRepoFilter(direction, state);
    }
}
