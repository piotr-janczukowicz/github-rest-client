package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPushRuleBypassRequestDataBuilder {

    private Long rulesetId;
    private String rulesetName;
    private Integer totalViolations;
    private String ruleType;

    private GitHubPushRuleBypassRequestDataBuilder() {}

    public static GitHubPushRuleBypassRequestDataBuilder builder() {
        return new GitHubPushRuleBypassRequestDataBuilder();
    }

    public static GitHubPushRuleBypassRequestDataBuilder builder(final GitHubPushRuleBypassRequestData from) {
        return new GitHubPushRuleBypassRequestDataBuilder()
                .rulesetId(from.rulesetId())
                .rulesetName(from.rulesetName())
                .totalViolations(from.totalViolations())
                .ruleType(from.ruleType());
    }

    public GitHubPushRuleBypassRequestDataBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubPushRuleBypassRequestDataBuilder rulesetName(final String rulesetName) {
        this.rulesetName = rulesetName;
        return this;
    }

    public GitHubPushRuleBypassRequestDataBuilder totalViolations(final Integer totalViolations) {
        this.totalViolations = totalViolations;
        return this;
    }

    public GitHubPushRuleBypassRequestDataBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitHubPushRuleBypassRequestData build() {
        return new GitHubPushRuleBypassRequestData(rulesetId, rulesetName, totalViolations, ruleType);
    }
}
