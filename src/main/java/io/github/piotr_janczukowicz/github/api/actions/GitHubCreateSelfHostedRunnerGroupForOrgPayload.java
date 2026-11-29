package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateSelfHostedRunnerGroupForOrgPayload(
        String name,
        @Nullable GitHubRunnerGroupVisibility visibility,
        @Nullable List<Long> selectedRepositoryIds,
        @Nullable List<Long> runners,
        @Nullable Boolean allowsPublicRepositories,
        @Nullable Boolean restrictedToWorkflows,
        @Nullable List<String> selectedWorkflows,
        @Nullable String networkConfigurationId) {
    public GitHubCreateSelfHostedRunnerGroupForOrgPayload {
        requireNonNull(name, "name");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
        runners = ListUtils.copy(runners);
        selectedWorkflows = ListUtils.copy(selectedWorkflows);
    }
}
