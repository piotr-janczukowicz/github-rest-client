package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget(
        GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {
    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget {
        requireNonNull(organizationProperty, "organizationProperty");
    }
}
