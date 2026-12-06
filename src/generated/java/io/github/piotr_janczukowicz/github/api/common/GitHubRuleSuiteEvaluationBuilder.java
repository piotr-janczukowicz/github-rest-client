package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteEvaluationBuilder {

    private GitHubRuleSuiteRuleSource ruleSource;
    private GitHubRuleSuiteRuleEvaluationEnforcement enforcement;
    private GitHubRuleSuiteRuleEvaluationResult result;
    private String ruleType;
    private GitHubRuleSuiteMetadata metadata;
    private String details;

    private GitHubRuleSuiteEvaluationBuilder() {}

    public static GitHubRuleSuiteEvaluationBuilder builder() {
        return new GitHubRuleSuiteEvaluationBuilder();
    }

    public static GitHubRuleSuiteEvaluationBuilder builder(final GitHubRuleSuiteEvaluation from) {
        return new GitHubRuleSuiteEvaluationBuilder()
                .ruleSource(from.ruleSource())
                .enforcement(from.enforcement())
                .result(from.result())
                .ruleType(from.ruleType())
                .metadata(from.metadata())
                .details(from.details());
    }

    public GitHubRuleSuiteEvaluationBuilder ruleSource(final GitHubRuleSuiteRuleSource ruleSource) {
        this.ruleSource = ruleSource;
        return this;
    }

    public GitHubRuleSuiteEvaluationBuilder enforcement(final GitHubRuleSuiteRuleEvaluationEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubRuleSuiteEvaluationBuilder result(final GitHubRuleSuiteRuleEvaluationResult result) {
        this.result = result;
        return this;
    }

    public GitHubRuleSuiteEvaluationBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitHubRuleSuiteEvaluationBuilder metadata(final GitHubRuleSuiteMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubRuleSuiteEvaluationBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public GitHubRuleSuiteEvaluation build() {
        return new GitHubRuleSuiteEvaluation(ruleSource, enforcement, result, ruleType, metadata, details);
    }
}
