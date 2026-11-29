package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubRunnerGroupsEnterprise(
        long id,
        String name,
        String visibility,
        @JsonProperty("default") boolean isDefault,
        @Nullable String selectedOrganizationsUrl,
        String runnersUrl,
        @Nullable String hostedRunnersUrl,
        @Nullable String networkConfigurationId,
        boolean allowsPublicRepositories,
        @Nullable Boolean workflowRestrictionsReadOnly,
        @Nullable Boolean restrictedToWorkflows,
        @Nullable List<String> selectedWorkflows) {
    public GitHubRunnerGroupsEnterprise {
        requireNonNull(name, "name");
        requireNonNull(visibility, "visibility");
        requireNonNull(runnersUrl, "runnersUrl");
    }
}
