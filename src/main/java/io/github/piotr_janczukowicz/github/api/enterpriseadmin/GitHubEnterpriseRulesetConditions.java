package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRefName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubEnterpriseRulesetConditions(
        @Nullable GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName,
        @Nullable GitHubRepositoryRulesetConditionsRefName refName,
        @Nullable GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty,
        @Nullable GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId,

        @Nullable GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {
    public GitHubEnterpriseRulesetConditions {
        if ((organizationName == null && organizationId == null && organizationProperty == null)
                || (organizationName != null && organizationId != null)
                || (organizationName != null && organizationProperty != null)
                || (organizationId != null && organizationProperty != null)) {
            throw new IllegalArgumentException(
                    "exactly one of organizationName, organizationId or organizationProperty is required");
        }
        if ((repositoryName == null && repositoryProperty == null)
                || (repositoryName != null && repositoryProperty != null)) {
            throw new IllegalArgumentException("exactly one of repositoryName or repositoryProperty is required");
        }
    }
}
