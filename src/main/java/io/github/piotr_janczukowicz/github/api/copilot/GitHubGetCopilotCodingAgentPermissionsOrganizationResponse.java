package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetCopilotCodingAgentPermissionsOrganizationResponse(
        GitHubCopilotCodingAgentEnabledRepositories enabledRepositories,
        @Nullable String selectedRepositoriesUrl) {
    public GitHubGetCopilotCodingAgentPermissionsOrganizationResponse {
        requireNonNull(enabledRepositories, "enabledRepositories");
    }
}
