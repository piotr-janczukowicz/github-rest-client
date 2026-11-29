package io.github.piotr_janczukowicz.github.api.agentautomations;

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
public record GitHubListRepoAutomationTasksTask(
        String id,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String name,
        @Nullable List<GitHubListRepoAutomationTasksTaskClient> clients,
        @Nullable GitHubListRepoAutomationTasksTaskCreator creator,
        @Nullable GitHubListRepoAutomationTasksTaskCreatorType creatorType,
        @Deprecated @Nullable List<GitHubListRepoAutomationTasksTaskUserCollaborator> userCollaborators,
        @Nullable GitHubListRepoAutomationTasksTaskOwner owner,
        @Nullable GitHubListRepoAutomationTasksTaskRepository repository,
        GitHubListRepoAutomationTasksTaskState state,
        @Nullable Integer sessionCount,
        @Nullable List<GitHubListRepoAutomationTasksTaskArtifact> artifacts,
        @Nullable Instant archivedAt,
        @Nullable Instant updatedAt,
        Instant createdAt,
        @Nullable GitHubListRepoAutomationTasksTaskCustomAgent customAgent) {
    public GitHubListRepoAutomationTasksTask {
        requireNonNull(id, "id");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
    }
}
