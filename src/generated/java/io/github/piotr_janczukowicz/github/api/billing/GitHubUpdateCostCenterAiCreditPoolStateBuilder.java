package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCostCenterAiCreditPoolStateBuilder {

    private Double targetAmount;
    private Double currentAmount;

    private GitHubUpdateCostCenterAiCreditPoolStateBuilder() {}

    public static GitHubUpdateCostCenterAiCreditPoolStateBuilder builder() {
        return new GitHubUpdateCostCenterAiCreditPoolStateBuilder();
    }

    public static GitHubUpdateCostCenterAiCreditPoolStateBuilder builder(final GitHubUpdateCostCenterAiCreditPoolState from) {
        return new GitHubUpdateCostCenterAiCreditPoolStateBuilder()
                .targetAmount(from.targetAmount())
                .currentAmount(from.currentAmount());
    }

    public GitHubUpdateCostCenterAiCreditPoolStateBuilder targetAmount(final Double targetAmount) {
        this.targetAmount = targetAmount;
        return this;
    }

    public GitHubUpdateCostCenterAiCreditPoolStateBuilder currentAmount(final Double currentAmount) {
        this.currentAmount = currentAmount;
        return this;
    }

    public GitHubUpdateCostCenterAiCreditPoolState build() {
        return new GitHubUpdateCostCenterAiCreditPoolState(targetAmount, currentAmount);
    }
}
