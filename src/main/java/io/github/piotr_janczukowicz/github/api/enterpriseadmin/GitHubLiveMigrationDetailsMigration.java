package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLiveMigrationDetailsMigration(
        String migrationId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String status,
        String sourceOrganizationLogin,
        String targetOrganizationLogin,
        String sourceRepositoryName,
        @Nullable Boolean sourceRepositoryArchived,
        String targetRepositoryName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String targetVisibility,
        String targetApiEndpoint,
        long targetMigrationId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant startedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant completedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant expiresAt,
        List<GitHubLiveMigrationDetailsMigrationRepository> repositories) {
    public GitHubLiveMigrationDetailsMigration {
        requireNonNull(migrationId, "migrationId");
        requireNonNull(sourceOrganizationLogin, "sourceOrganizationLogin");
        requireNonNull(targetOrganizationLogin, "targetOrganizationLogin");
        requireNonNull(sourceRepositoryName, "sourceRepositoryName");
        requireNonNull(targetRepositoryName, "targetRepositoryName");
        requireNonNull(targetApiEndpoint, "targetApiEndpoint");
        requireNonNull(repositories, "repositories");
    }
}
