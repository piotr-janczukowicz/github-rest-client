package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRefName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty;

@Generated
public final class GitHubEnterpriseRulesetConditionsBuilder {

    private GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName;
    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;
    private GitHubRepositoryRulesetConditionsRefName refName;
    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;
    private GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId;
    private GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty;

    private GitHubEnterpriseRulesetConditionsBuilder() {}

    public static GitHubEnterpriseRulesetConditionsBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsBuilder builder(final GitHubEnterpriseRulesetConditions from) {
        return new GitHubEnterpriseRulesetConditionsBuilder()
                .organizationName(from.organizationName())
                .repositoryName(from.repositoryName())
                .refName(from.refName())
                .repositoryProperty(from.repositoryProperty())
                .organizationId(from.organizationId())
                .organizationProperty(from.organizationProperty());
    }

    public GitHubEnterpriseRulesetConditionsBuilder organizationName(final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsBuilder refName(final GitHubRepositoryRulesetConditionsRefName refName) {
        this.refName = refName;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsBuilder organizationId(final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsBuilder organizationProperty(final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {
        this.organizationProperty = organizationProperty;
        return this;
    }

    public GitHubEnterpriseRulesetConditions build() {
        return new GitHubEnterpriseRulesetConditions(organizationName, repositoryName, refName, repositoryProperty, organizationId, organizationProperty);
    }
}
