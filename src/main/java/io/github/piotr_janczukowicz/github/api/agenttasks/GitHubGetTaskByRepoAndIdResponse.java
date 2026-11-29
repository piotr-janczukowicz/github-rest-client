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
public record GitHubGetTaskByRepoAndIdResponse(
        String id,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String name,
        @Nullable GitHubGetTaskByRepoAndIdResponseCreator creator,
        @Nullable GitHubGetTaskByRepoAndIdResponseCreatorType creatorType,
        @Deprecated @Nullable List<GitHubGetTaskByRepoAndIdResponseUserCollaborator> userCollaborators,
        @Nullable GitHubGetTaskByRepoAndIdResponseOwner owner,
        @Nullable GitHubGetTaskByRepoAndIdResponseRepository repository,
        GitHubGetTaskByRepoAndIdResponseState state,
        @Nullable Integer sessionCount,
        @Nullable List<GitHubGetTaskByRepoAndIdResponseArtifact> artifacts,
        @Nullable Instant archivedAt,
        @Nullable Instant updatedAt,
        Instant createdAt,
        @Nullable GitHubGetTaskByRepoAndIdResponseCustomAgent customAgent,
        @Nullable List<GitHubGetTaskByRepoAndIdResponseSession> sessions) {
    public GitHubGetTaskByRepoAndIdResponse {
        requireNonNull(id, "id");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
    }
}
