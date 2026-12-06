package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty;

@Generated
public final class GitHubActionsPolicyOrgConditionsBuilder {

    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;
    private GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath;
    private GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId;
    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;

    private GitHubActionsPolicyOrgConditionsBuilder() {}

    public static GitHubActionsPolicyOrgConditionsBuilder builder() {
        return new GitHubActionsPolicyOrgConditionsBuilder();
    }

    public static GitHubActionsPolicyOrgConditionsBuilder builder(final GitHubActionsPolicyOrgConditions from) {
        return new GitHubActionsPolicyOrgConditionsBuilder()
                .repositoryName(from.repositoryName())
                .workflowPath(from.workflowPath())
                .repositoryId(from.repositoryId())
                .repositoryProperty(from.repositoryProperty());
    }

    public GitHubActionsPolicyOrgConditionsBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubActionsPolicyOrgConditionsBuilder workflowPath(final GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath) {
        this.workflowPath = workflowPath;
        return this;
    }

    public GitHubActionsPolicyOrgConditionsBuilder repositoryId(final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubActionsPolicyOrgConditionsBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubActionsPolicyOrgConditions build() {
        return new GitHubActionsPolicyOrgConditions(repositoryName, workflowPath, repositoryId, repositoryProperty);
    }
}
