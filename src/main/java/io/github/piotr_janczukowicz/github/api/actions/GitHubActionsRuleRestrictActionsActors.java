package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@GhesVersions(since = "3.23")
public record GitHubActionsRuleRestrictActionsActors(
        GitHubActionsRuleRestrictActionsActorsType type,
        @Nullable GitHubActionsRuleRestrictActionsActorsParameters parameters)
        implements GitHubActionsRule {
    public GitHubActionsRuleRestrictActionsActors {
        requireNonNull(type, "type");
    }
}
