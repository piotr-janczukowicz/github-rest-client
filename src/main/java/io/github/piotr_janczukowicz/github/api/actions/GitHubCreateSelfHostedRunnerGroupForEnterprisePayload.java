package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateSelfHostedRunnerGroupForEnterprisePayload(
        String name,
        @Nullable GitHubRunnerGroupVisibilityForEnterprise visibility,
        @Nullable List<Long> selectedOrganizationIds,
        @Nullable List<Long> runners,
        @Nullable Boolean allowsPublicRepositories,
        @Nullable Boolean restrictedToWorkflows,
        @Nullable List<String> selectedWorkflows,
        @Nullable String networkConfigurationId) {
    public GitHubCreateSelfHostedRunnerGroupForEnterprisePayload {
        requireNonNull(name, "name");
        selectedOrganizationIds = ListUtils.copy(selectedOrganizationIds);
        runners = ListUtils.copy(runners);
        selectedWorkflows = ListUtils.copy(selectedWorkflows);
    }
}
