package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryRuleParamsDismissalRestriction(
        @Nullable List<GitHubRepositoryRuleParamsActor> allowedActors, boolean enabled) {
    public GitHubRepositoryRuleParamsDismissalRestriction {
        allowedActors = ListUtils.copy(allowedActors);
    }
}
