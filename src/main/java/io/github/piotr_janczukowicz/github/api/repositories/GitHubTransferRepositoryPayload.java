package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubTransferRepositoryPayload(
        String newOwner,
        @Nullable String newName,
        @Nullable Map<String, Object> customProperties,
        @Nullable List<Long> teamIds) {
    public GitHubTransferRepositoryPayload {
        requireNonNull(newOwner, "newOwner");
        customProperties = MapUtils.deepCopy(customProperties);
        teamIds = ListUtils.copy(teamIds);
    }
}
