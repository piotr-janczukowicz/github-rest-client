package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteEvaluateStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListResult;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;

@Generated
public final class GitHubListOrgRuleSuitesFilterBuilder {

    private String ref;
    private String repositoryName;
    private GitHubRuleSuiteTimePeriod timePeriod;
    private String actorName;
    private GitHubRuleSuiteListResult ruleSuiteResult;
    private GitHubRuleSuiteEvaluateStatus evaluateStatus;

    private GitHubListOrgRuleSuitesFilterBuilder() {}

    public static GitHubListOrgRuleSuitesFilterBuilder builder() {
        return new GitHubListOrgRuleSuitesFilterBuilder();
    }

    public static GitHubListOrgRuleSuitesFilterBuilder builder(final GitHubListOrgRuleSuitesFilter from) {
        return new GitHubListOrgRuleSuitesFilterBuilder()
                .ref(from.ref())
                .repositoryName(from.repositoryName())
                .timePeriod(from.timePeriod())
                .actorName(from.actorName())
                .ruleSuiteResult(from.ruleSuiteResult())
                .evaluateStatus(from.evaluateStatus());
    }

    public GitHubListOrgRuleSuitesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListOrgRuleSuitesFilterBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubListOrgRuleSuitesFilterBuilder timePeriod(final GitHubRuleSuiteTimePeriod timePeriod) {
        this.timePeriod = timePeriod;
        return this;
    }

    public GitHubListOrgRuleSuitesFilterBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubListOrgRuleSuitesFilterBuilder ruleSuiteResult(final GitHubRuleSuiteListResult ruleSuiteResult) {
        this.ruleSuiteResult = ruleSuiteResult;
        return this;
    }

    public GitHubListOrgRuleSuitesFilterBuilder evaluateStatus(final GitHubRuleSuiteEvaluateStatus evaluateStatus) {
        this.evaluateStatus = evaluateStatus;
        return this;
    }

    public GitHubListOrgRuleSuitesFilter build() {
        return new GitHubListOrgRuleSuitesFilter(ref, repositoryName, timePeriod, actorName, ruleSuiteResult, evaluateStatus);
    }
}
