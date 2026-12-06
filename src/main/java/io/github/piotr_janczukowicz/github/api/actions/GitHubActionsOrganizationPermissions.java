package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubActionsOrganizationPermissions(
        GitHubEnabledRepositories enabledRepositories,
        @Nullable String selectedRepositoriesUrl,
        @Nullable GitHubAllowedActions allowedActions,
        @Nullable String selectedActionsUrl,
        @Nullable Boolean shaPinningRequired) {
    public GitHubActionsOrganizationPermissions {
        requireNonNull(enabledRepositories, "enabledRepositories");
    }
}
