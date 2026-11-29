package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsMigrationRepository(
        String sourceRepositoryUrl,
        String targetRepositoryUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String status) {
    public GitHubLiveMigrationDetailsMigrationRepository {
        requireNonNull(sourceRepositoryUrl, "sourceRepositoryUrl");
        requireNonNull(targetRepositoryUrl, "targetRepositoryUrl");
    }
}
