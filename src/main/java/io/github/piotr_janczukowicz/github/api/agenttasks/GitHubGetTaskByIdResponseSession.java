package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetTaskByIdResponseSession(
        String id,
        @Nullable String name,
        @Nullable GitHubGetTaskByIdResponseSessionUser user,
        @Nullable GitHubGetTaskByIdResponseSessionOwner owner,
        @Nullable GitHubGetTaskByIdResponseSessionRepository repository,
        @Nullable String taskId,
        GitHubGetTaskByIdResponseSessionState state,
        Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant completedAt,
        @Nullable String prompt,
        @Nullable String headRef,
        @Nullable String baseRef,
        @Nullable String model,
        @Nullable GitHubGetTaskByIdResponseSessionUsage usage,
        @Nullable GitHubGetTaskByIdResponseSessionError error) {
    public GitHubGetTaskByIdResponseSession {
        requireNonNull(id, "id");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
    }
}
