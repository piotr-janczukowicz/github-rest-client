package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubImmutableReleasesOrganizationSettings(
        GitHubImmutableReleasesEnforcedRepositories enforcedRepositories,
        @Nullable String selectedRepositoriesUrl) {
    public GitHubImmutableReleasesOrganizationSettings {
        requireNonNull(enforcedRepositories, "enforcedRepositories");
    }
}
