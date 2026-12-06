package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty;

@Generated
public final class GitHubActionsPolicyEnterpriseConditionsBuilder {

    private GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName;
    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;
    private GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath;
    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;
    private GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId;
    private GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty;

    private GitHubActionsPolicyEnterpriseConditionsBuilder() {}

    public static GitHubActionsPolicyEnterpriseConditionsBuilder builder() {
        return new GitHubActionsPolicyEnterpriseConditionsBuilder();
    }

    public static GitHubActionsPolicyEnterpriseConditionsBuilder builder(final GitHubActionsPolicyEnterpriseConditions from) {
        return new GitHubActionsPolicyEnterpriseConditionsBuilder()
                .organizationName(from.organizationName())
                .repositoryName(from.repositoryName())
                .workflowPath(from.workflowPath())
                .repositoryProperty(from.repositoryProperty())
                .organizationId(from.organizationId())
                .organizationProperty(from.organizationProperty());
    }

    public GitHubActionsPolicyEnterpriseConditionsBuilder organizationName(final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubActionsPolicyEnterpriseConditionsBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubActionsPolicyEnterpriseConditionsBuilder workflowPath(final GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath) {
        this.workflowPath = workflowPath;
        return this;
    }

    public GitHubActionsPolicyEnterpriseConditionsBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubActionsPolicyEnterpriseConditionsBuilder organizationId(final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubActionsPolicyEnterpriseConditionsBuilder organizationProperty(final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {
        this.organizationProperty = organizationProperty;
        return this;
    }

    public GitHubActionsPolicyEnterpriseConditions build() {
        return new GitHubActionsPolicyEnterpriseConditions(organizationName, repositoryName, workflowPath, repositoryProperty, organizationId, organizationProperty);
    }
}
