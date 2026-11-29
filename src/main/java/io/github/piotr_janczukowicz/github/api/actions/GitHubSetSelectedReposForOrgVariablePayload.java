package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSetSelectedReposForOrgVariablePayload(List<Long> selectedRepositoryIds) {
    public GitHubSetSelectedReposForOrgVariablePayload {
        selectedRepositoryIds = ListUtils.copyOf(selectedRepositoryIds, "selectedRepositoryIds");
    }
}
