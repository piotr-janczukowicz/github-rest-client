package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName(
        @Nullable List<String> include, @Nullable List<String> exclude) {
    public GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName {
        include = ListUtils.copy(include);
        exclude = ListUtils.copy(exclude);
    }
}
