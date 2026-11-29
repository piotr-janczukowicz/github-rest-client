package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateTaskInRepoResponse(
        String id,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String name,
        @Nullable GitHubCreateTaskInRepoResponseCreator creator,
        @Nullable GitHubCreateTaskInRepoResponseCreatorType creatorType,
        @Deprecated @Nullable List<GitHubCreateTaskInRepoResponseUserCollaborator> userCollaborators,
        @Nullable GitHubCreateTaskInRepoResponseOwner owner,
        @Nullable GitHubCreateTaskInRepoResponseRepository repository,
        GitHubCreateTaskInRepoResponseState state,
        @Nullable Integer sessionCount,
        @Nullable List<GitHubCreateTaskInRepoResponseArtifact> artifacts,
        @Nullable Instant archivedAt,
        @Nullable Instant updatedAt,
        Instant createdAt,
        @Nullable GitHubCreateTaskInRepoResponseCustomAgent customAgent) {
    public GitHubCreateTaskInRepoResponse {
        requireNonNull(id, "id");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
    }
}
