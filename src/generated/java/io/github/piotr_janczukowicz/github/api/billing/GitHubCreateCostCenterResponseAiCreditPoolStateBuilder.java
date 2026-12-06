package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCostCenterResponseAiCreditPoolStateBuilder {

    private Double targetAmount;
    private Double currentAmount;

    private GitHubCreateCostCenterResponseAiCreditPoolStateBuilder() {}

    public static GitHubCreateCostCenterResponseAiCreditPoolStateBuilder builder() {
        return new GitHubCreateCostCenterResponseAiCreditPoolStateBuilder();
    }

    public static GitHubCreateCostCenterResponseAiCreditPoolStateBuilder builder(final GitHubCreateCostCenterResponseAiCreditPoolState from) {
        return new GitHubCreateCostCenterResponseAiCreditPoolStateBuilder()
                .targetAmount(from.targetAmount())
                .currentAmount(from.currentAmount());
    }

    public GitHubCreateCostCenterResponseAiCreditPoolStateBuilder targetAmount(final Double targetAmount) {
        this.targetAmount = targetAmount;
        return this;
    }

    public GitHubCreateCostCenterResponseAiCreditPoolStateBuilder currentAmount(final Double currentAmount) {
        this.currentAmount = currentAmount;
        return this;
    }

    public GitHubCreateCostCenterResponseAiCreditPoolState build() {
        return new GitHubCreateCostCenterResponseAiCreditPoolState(targetAmount, currentAmount);
    }
}
