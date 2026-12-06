package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSetGithubActionsPermissionsOrganizationPayload(
        GitHubEnabledRepositories enabledRepositories,
        @Nullable GitHubAllowedActions allowedActions,
        @Nullable Boolean shaPinningRequired) {
    public GitHubSetGithubActionsPermissionsOrganizationPayload {
        requireNonNull(enabledRepositories, "enabledRepositories");
    }
}
