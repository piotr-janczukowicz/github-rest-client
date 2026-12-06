package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty(
        @Nullable List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> include,
        @Nullable List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> exclude) {
    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty {
        include = ListUtils.copy(include);
        exclude = ListUtils.copy(exclude);
    }
}
