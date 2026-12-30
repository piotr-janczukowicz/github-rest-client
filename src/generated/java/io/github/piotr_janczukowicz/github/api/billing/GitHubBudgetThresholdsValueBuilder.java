package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBudgetThresholdsValueBuilder {

    private int userCount;

    private GitHubBudgetThresholdsValueBuilder() {}

    public static GitHubBudgetThresholdsValueBuilder builder() {
        return new GitHubBudgetThresholdsValueBuilder();
    }

    public static GitHubBudgetThresholdsValueBuilder builder(final GitHubBudgetThresholdsValue from) {
        return new GitHubBudgetThresholdsValueBuilder()
                .userCount(from.userCount());
    }

    public GitHubBudgetThresholdsValueBuilder userCount(final int userCount) {
        this.userCount = userCount;
        return this;
    }

    public GitHubBudgetThresholdsValue build() {
        return new GitHubBudgetThresholdsValue(userCount);
    }
}
