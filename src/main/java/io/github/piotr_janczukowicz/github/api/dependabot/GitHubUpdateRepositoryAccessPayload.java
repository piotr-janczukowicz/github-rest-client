package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateRepositoryAccessPayload(
        @Nullable List<Long> repositoryIdsToAdd, @Nullable List<Long> repositoryIdsToRemove) {
    public GitHubUpdateRepositoryAccessPayload {
        repositoryIdsToAdd = ListUtils.copy(repositoryIdsToAdd);
        repositoryIdsToRemove = ListUtils.copy(repositoryIdsToRemove);
    }
}
