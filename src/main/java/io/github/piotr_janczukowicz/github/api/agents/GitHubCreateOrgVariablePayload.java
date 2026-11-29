package io.github.piotr_janczukowicz.github.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
public record GitHubCreateOrgVariablePayload(
        String name,
        String value,
        GitHubOrgVariableVisibility visibility,
        @Nullable List<Long> selectedRepositoryIds) {
    public GitHubCreateOrgVariablePayload {
        requireNonNull(name, "name");
        requireNonNull(value, "value");
        requireNonNull(visibility, "visibility");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }
}
