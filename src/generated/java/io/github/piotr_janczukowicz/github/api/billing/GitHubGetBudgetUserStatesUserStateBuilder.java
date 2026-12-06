package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetBudgetUserStatesUserStateBuilder {

    private String user;
    private double consumedAmount;
    private double targetAmount;
    private String overrideBudgetId;

    private GitHubGetBudgetUserStatesUserStateBuilder() {}

    public static GitHubGetBudgetUserStatesUserStateBuilder builder() {
        return new GitHubGetBudgetUserStatesUserStateBuilder();
    }

    public static GitHubGetBudgetUserStatesUserStateBuilder builder(final GitHubGetBudgetUserStatesUserState from) {
        return new GitHubGetBudgetUserStatesUserStateBuilder()
                .user(from.user())
                .consumedAmount(from.consumedAmount())
                .targetAmount(from.targetAmount())
                .overrideBudgetId(from.overrideBudgetId());
    }

    public GitHubGetBudgetUserStatesUserStateBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetBudgetUserStatesUserStateBuilder consumedAmount(final double consumedAmount) {
        this.consumedAmount = consumedAmount;
        return this;
    }

    public GitHubGetBudgetUserStatesUserStateBuilder targetAmount(final double targetAmount) {
        this.targetAmount = targetAmount;
        return this;
    }

    public GitHubGetBudgetUserStatesUserStateBuilder overrideBudgetId(final String overrideBudgetId) {
        this.overrideBudgetId = overrideBudgetId;
        return this;
    }

    public GitHubGetBudgetUserStatesUserState build() {
        return new GitHubGetBudgetUserStatesUserState(user, consumedAmount, targetAmount, overrideBudgetId);
    }
}
