package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetBudgetUserStatesBuilder {

    private List<GitHubGetBudgetUserStatesUserState> userStates;
    private boolean hasNextPage;
    private int totalCount;

    private GitHubGetBudgetUserStatesBuilder() {}

    public static GitHubGetBudgetUserStatesBuilder builder() {
        return new GitHubGetBudgetUserStatesBuilder();
    }

    public static GitHubGetBudgetUserStatesBuilder builder(final GitHubGetBudgetUserStates from) {
        return new GitHubGetBudgetUserStatesBuilder()
                .userStates(from.userStates())
                .hasNextPage(from.hasNextPage())
                .totalCount(from.totalCount());
    }

    public GitHubGetBudgetUserStatesBuilder userStates(final List<GitHubGetBudgetUserStatesUserState> userStates) {
        this.userStates = userStates;
        return this;
    }

    public GitHubGetBudgetUserStatesBuilder hasNextPage(final boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitHubGetBudgetUserStatesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubGetBudgetUserStates build() {
        return new GitHubGetBudgetUserStates(userStates, hasNextPage, totalCount);
    }
}
