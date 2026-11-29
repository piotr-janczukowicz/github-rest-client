package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload(
        @Nullable String name,
        @Nullable GitHubRunnerGroupVisibilityForEnterprise visibility,
        @Nullable Boolean allowsPublicRepositories,
        @Nullable Boolean restrictedToWorkflows,
        @Nullable List<String> selectedWorkflows,
        @Nullable OptionalNull<String> networkConfigurationId) {
    public GitHubUpdateSelfHostedRunnerGroupForEnterprisePayload {
        selectedWorkflows = ListUtils.copy(selectedWorkflows);
    }
}
