package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubSetGithubActionsPermissionsEnterprisePayload(
        GitHubEnabledOrganizations enabledOrganizations,
        @Nullable GitHubAllowedActions allowedActions,
        @Nullable Boolean shaPinningRequired) {
    public GitHubSetGithubActionsPermissionsEnterprisePayload {
        requireNonNull(enabledOrganizations, "enabledOrganizations");
    }
}
