package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubImmutableReleasesSelectedRepositoriesPage(
        int totalCount, List<GitHubMinimalRepository> repositories) {
    public GitHubImmutableReleasesSelectedRepositoriesPage {
        requireNonNull(repositories, "repositories");
    }
}
