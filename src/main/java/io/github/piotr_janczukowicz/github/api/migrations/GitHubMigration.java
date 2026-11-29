package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubMigration(
        long id,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser owner,
        String guid,
        String state,
        boolean lockRepositories,
        boolean excludeMetadata,
        boolean excludeGitData,
        boolean excludeAttachments,
        boolean excludeReleases,
        boolean excludeOwnerProjects,
        boolean orgMetadataOnly,
        String url,
        Instant createdAt,
        Instant updatedAt,
        String nodeId,
        @Nullable String archiveUrl,
        @Nullable List<String> exclude,
        List<GitHubSimpleRepository> repositories) {
    public GitHubMigration {
        requireNonNull(guid, "guid");
        requireNonNull(state, "state");
        requireNonNull(url, "url");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(repositories, "repositories");
    }
}
