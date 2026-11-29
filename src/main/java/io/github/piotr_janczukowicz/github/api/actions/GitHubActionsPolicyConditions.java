package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubActionsPolicyConditions(
        @Nullable GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty,
        @Nullable GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName,
        @Nullable GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId,

        @Nullable GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {}
