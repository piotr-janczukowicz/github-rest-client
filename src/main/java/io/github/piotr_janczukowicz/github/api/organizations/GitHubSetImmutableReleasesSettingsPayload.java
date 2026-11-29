package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSetImmutableReleasesSettingsPayload(
        GitHubImmutableReleasesEnforcedRepositories enforcedRepositories,
        @Nullable List<Long> selectedRepositoryIds) {
    public GitHubSetImmutableReleasesSettingsPayload {
        requireNonNull(enforcedRepositories, "enforcedRepositories");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }
}
