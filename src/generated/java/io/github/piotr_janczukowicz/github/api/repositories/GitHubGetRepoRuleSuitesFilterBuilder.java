package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluateStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListResult;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubGetRepoRuleSuitesFilterBuilder {

    private String ref;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private String actorName;
    private GitHubRuleSuiteListResult ruleSuiteResult;
    private GitHubRuleSuiteEvaluateStatus evaluateStatus;

    private GitHubGetRepoRuleSuitesFilterBuilder() {}

    public static GitHubGetRepoRuleSuitesFilterBuilder builder() {
        return new GitHubGetRepoRuleSuitesFilterBuilder();
    }

    public static GitHubGetRepoRuleSuitesFilterBuilder builder(final GitHubGetRepoRuleSuitesFilter from) {
        return new GitHubGetRepoRuleSuitesFilterBuilder()
                .ref(from.ref())
                .timePeriod(from.timePeriod())
                .actorName(from.actorName())
                .ruleSuiteResult(from.ruleSuiteResult())
                .evaluateStatus(from.evaluateStatus());
    }

    public GitHubGetRepoRuleSuitesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubGetRepoRuleSuitesFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubGetRepoRuleSuitesFilterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubGetRepoRuleSuitesFilterBuilder ruleSuiteResult(final GitHubRuleSuiteListResult ruleSuiteResult) {
        this.ruleSuiteResult = ruleSuiteResult;
        return this;
    }

    public GitHubGetRepoRuleSuitesFilterBuilder evaluateStatus(final GitHubRuleSuiteEvaluateStatus evaluateStatus) {
        this.evaluateStatus = evaluateStatus;
        return this;
    }

    public GitHubGetRepoRuleSuitesFilter build() {
        return new GitHubGetRepoRuleSuitesFilter(ref, timePeriod, actorName, ruleSuiteResult, evaluateStatus);
    }
}
