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
public record GitHubGetTaskByIdResponse(
        String id,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String name,
        @Nullable GitHubGetTaskByIdResponseCreator creator,
        @Nullable GitHubGetTaskByIdResponseCreatorType creatorType,
        @Deprecated @Nullable List<GitHubGetTaskByIdResponseUserCollaborator> userCollaborators,
        @Nullable GitHubGetTaskByIdResponseOwner owner,
        @Nullable GitHubGetTaskByIdResponseRepository repository,
        GitHubGetTaskByIdResponseState state,
        @Nullable Integer sessionCount,
        @Nullable List<GitHubGetTaskByIdResponseArtifact> artifacts,
        @Nullable Instant archivedAt,
        @Nullable Instant updatedAt,
        Instant createdAt,
        @Nullable GitHubGetTaskByIdResponseCustomAgent customAgent,
        @Nullable List<GitHubGetTaskByIdResponseSession> sessions) {
    public GitHubGetTaskByIdResponse {
        requireNonNull(id, "id");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
    }
}
