package io.github.piotr_janczukowicz.github.api.agents;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdateOrgVariablePayload(
        @Nullable String name,
        @Nullable String value,
        @Nullable GitHubOrgVariableVisibility visibility,
        @Nullable List<Long> selectedRepositoryIds) {
    public GitHubUpdateOrgVariablePayload {
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }
}
