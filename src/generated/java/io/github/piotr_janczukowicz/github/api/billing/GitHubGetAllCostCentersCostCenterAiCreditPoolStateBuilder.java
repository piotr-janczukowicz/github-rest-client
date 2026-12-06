package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder {

    private Double targetAmount;
    private Double currentAmount;

    private GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder() {}

    public static GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder builder() {
        return new GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder();
    }

    public static GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder builder(final GitHubGetAllCostCentersCostCenterAiCreditPoolState from) {
        return new GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder()
                .targetAmount(from.targetAmount())
                .currentAmount(from.currentAmount());
    }

    public GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder targetAmount(final Double targetAmount) {
        this.targetAmount = targetAmount;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder currentAmount(final Double currentAmount) {
        this.currentAmount = currentAmount;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterAiCreditPoolState build() {
        return new GitHubGetAllCostCentersCostCenterAiCreditPoolState(targetAmount, currentAmount);
    }
}
