package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload(List<Long> selectedRepositoryIds) {
    public GitHubSetSelectedRepositoriesEnabledGithubActionsOrganizationPayload {
        selectedRepositoryIds = ListUtils.copyOf(selectedRepositoryIds, "selectedRepositoryIds");
    }
}
