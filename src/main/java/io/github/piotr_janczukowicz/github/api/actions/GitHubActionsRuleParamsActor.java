package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.GhesVersions;

@JsonInclude(JsonInclude.Include.NON_NULL)
@GhesVersions(since = "3.23")
public record GitHubActionsRuleParamsActor(long id, GitHubActionsRuleParamsActorType type) {
    public GitHubActionsRuleParamsActor {
        requireNonNull(type, "type");
    }
}
