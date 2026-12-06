package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCostCenterAiCreditPoolStateBuilder {

    private Double targetAmount;
    private Double currentAmount;

    private GitHubGetCostCenterAiCreditPoolStateBuilder() {}

    public static GitHubGetCostCenterAiCreditPoolStateBuilder builder() {
        return new GitHubGetCostCenterAiCreditPoolStateBuilder();
    }

    public static GitHubGetCostCenterAiCreditPoolStateBuilder builder(final GitHubGetCostCenterAiCreditPoolState from) {
        return new GitHubGetCostCenterAiCreditPoolStateBuilder()
                .targetAmount(from.targetAmount())
                .currentAmount(from.currentAmount());
    }

    public GitHubGetCostCenterAiCreditPoolStateBuilder targetAmount(final Double targetAmount) {
        this.targetAmount = targetAmount;
        return this;
    }

    public GitHubGetCostCenterAiCreditPoolStateBuilder currentAmount(final Double currentAmount) {
        this.currentAmount = currentAmount;
        return this;
    }

    public GitHubGetCostCenterAiCreditPoolState build() {
        return new GitHubGetCostCenterAiCreditPoolState(targetAmount, currentAmount);
    }
}
