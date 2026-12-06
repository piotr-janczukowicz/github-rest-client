package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload(List<Long> selectedRepositoryIds) {
    public GitHubSetSelectedRepositoriesSelfHostedRunnersOrganizationPayload {
        selectedRepositoryIds = ListUtils.copyOf(selectedRepositoryIds, "selectedRepositoryIds");
    }
}
