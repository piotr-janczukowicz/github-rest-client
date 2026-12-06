package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty;

@Generated
public final class GitHubActionsPolicyConditionsBuilder {

    private GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath;
    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;
    private GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId;
    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;
    private GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName;
    private GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId;
    private GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty;

    private GitHubActionsPolicyConditionsBuilder() {}

    public static GitHubActionsPolicyConditionsBuilder builder() {
        return new GitHubActionsPolicyConditionsBuilder();
    }

    public static GitHubActionsPolicyConditionsBuilder builder(final GitHubActionsPolicyConditions from) {
        return new GitHubActionsPolicyConditionsBuilder()
                .workflowPath(from.workflowPath())
                .repositoryName(from.repositoryName())
                .repositoryId(from.repositoryId())
                .repositoryProperty(from.repositoryProperty())
                .organizationName(from.organizationName())
                .organizationId(from.organizationId())
                .organizationProperty(from.organizationProperty());
    }

    public GitHubActionsPolicyConditionsBuilder workflowPath(final GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath) {
        this.workflowPath = workflowPath;
        return this;
    }

    public GitHubActionsPolicyConditionsBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubActionsPolicyConditionsBuilder repositoryId(final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubActionsPolicyConditionsBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubActionsPolicyConditionsBuilder organizationName(final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubActionsPolicyConditionsBuilder organizationId(final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubActionsPolicyConditionsBuilder organizationProperty(final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {
        this.organizationProperty = organizationProperty;
        return this;
    }

    public GitHubActionsPolicyConditions build() {
        return new GitHubActionsPolicyConditions(workflowPath, repositoryName, repositoryId, repositoryProperty, organizationName, organizationId, organizationProperty);
    }
}
