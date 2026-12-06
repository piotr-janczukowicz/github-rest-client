package io.github.piotr_janczukowicz.github.api.agenttasks;

import java.time.Instant;
import java.util.List;

public final class AgentTasksCatalogFixtures {

    private AgentTasksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateTaskInRepoPayload createTaskInRepoPayload() {
        return GitHubCreateTaskInRepoPayloadBuilder.builder()
                .prompt("prompt")
                .model("model")
                .customAgent("custom_agent")
                .createPullRequest(true)
                .baseRef("base_ref")
                .headRef("head_ref")
                .build();
    }

    public static GitHubCreateTaskInRepoResponse createTaskInRepoResponse() {
        return GitHubCreateTaskInRepoResponseBuilder.builder()
                .id("id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .creator(createTaskInRepoResponseCreator())
                .creatorType(GitHubCreateTaskInRepoResponseCreatorType.USER)
                .userCollaborators(List.of(createTaskInRepoResponseUserCollaborator()))
                .owner(createTaskInRepoResponseOwner())
                .repository(createTaskInRepoResponseRepository())
                .state(GitHubCreateTaskInRepoResponseState.QUEUED)
                .sessionCount(1)
                .artifacts(List.of(createTaskInRepoResponseArtifact()))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customAgent(createTaskInRepoResponseCustomAgent())
                .build();
    }

    public static GitHubCreateTaskInRepoResponseArtifact createTaskInRepoResponseArtifact() {
        return GitHubCreateTaskInRepoResponseArtifactBuilder.builder()
                .provider(GitHubCreateTaskInRepoResponseArtifactProvider.GITHUB)
                .type(GitHubCreateTaskInRepoResponseArtifactType.PULL)
                .data(createTaskInRepoResponseArtifactDataById())
                .build();
    }

    public static GitHubCreateTaskInRepoResponseArtifactDataById createTaskInRepoResponseArtifactDataById() {
        return GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder.builder()
                .id(3_000_000_000L)
                .globalId("global_id")
                .build();
    }

    public static GitHubCreateTaskInRepoResponseArtifactDataByRef createTaskInRepoResponseArtifactDataByRef() {
        return GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder.builder()
                .headRef("head_ref")
                .baseRef("base_ref")
                .build();
    }

    public static GitHubCreateTaskInRepoResponseCreator createTaskInRepoResponseCreator() {
        return GitHubCreateTaskInRepoResponseCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubCreateTaskInRepoResponseCustomAgent createTaskInRepoResponseCustomAgent() {
        return GitHubCreateTaskInRepoResponseCustomAgentBuilder.builder()
                .id("id")
                .build();
    }

    public static GitHubCreateTaskInRepoResponseOwner createTaskInRepoResponseOwner() {
        return GitHubCreateTaskInRepoResponseOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubCreateTaskInRepoResponseRepository createTaskInRepoResponseRepository() {
        return GitHubCreateTaskInRepoResponseRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubCreateTaskInRepoResponseUserCollaborator createTaskInRepoResponseUserCollaborator() {
        return GitHubCreateTaskInRepoResponseUserCollaboratorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponse getTaskByIdResponse() {
        return GitHubGetTaskByIdResponseBuilder.builder()
                .id("id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .creator(getTaskByIdResponseCreator())
                .creatorType(GitHubGetTaskByIdResponseCreatorType.USER)
                .userCollaborators(List.of(getTaskByIdResponseUserCollaborator()))
                .owner(getTaskByIdResponseOwner())
                .repository(getTaskByIdResponseRepository())
                .state(GitHubGetTaskByIdResponseState.QUEUED)
                .sessionCount(1)
                .artifacts(List.of(getTaskByIdResponseArtifact()))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customAgent(getTaskByIdResponseCustomAgent())
                .sessions(List.of(getTaskByIdResponseSession()))
                .build();
    }

    public static GitHubGetTaskByIdResponseArtifact getTaskByIdResponseArtifact() {
        return GitHubGetTaskByIdResponseArtifactBuilder.builder()
                .provider(GitHubGetTaskByIdResponseArtifactProvider.GITHUB)
                .type(GitHubGetTaskByIdResponseArtifactType.PULL)
                .data(getTaskByIdResponseArtifactDataById())
                .build();
    }

    public static GitHubGetTaskByIdResponseArtifactDataById getTaskByIdResponseArtifactDataById() {
        return GitHubGetTaskByIdResponseArtifactDataByIdBuilder.builder()
                .id(3_000_000_000L)
                .globalId("global_id")
                .build();
    }

    public static GitHubGetTaskByIdResponseArtifactDataByRef getTaskByIdResponseArtifactDataByRef() {
        return GitHubGetTaskByIdResponseArtifactDataByRefBuilder.builder()
                .headRef("head_ref")
                .baseRef("base_ref")
                .build();
    }

    public static GitHubGetTaskByIdResponseCreator getTaskByIdResponseCreator() {
        return GitHubGetTaskByIdResponseCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponseCustomAgent getTaskByIdResponseCustomAgent() {
        return GitHubGetTaskByIdResponseCustomAgentBuilder.builder().id("id").build();
    }

    public static GitHubGetTaskByIdResponseOwner getTaskByIdResponseOwner() {
        return GitHubGetTaskByIdResponseOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponseRepository getTaskByIdResponseRepository() {
        return GitHubGetTaskByIdResponseRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponseSession getTaskByIdResponseSession() {
        return GitHubGetTaskByIdResponseSessionBuilder.builder()
                .id("id")
                .name("name")
                .user(getTaskByIdResponseSessionUser())
                .owner(getTaskByIdResponseSessionOwner())
                .repository(getTaskByIdResponseSessionRepository())
                .taskId("task_id")
                .state(GitHubGetTaskByIdResponseSessionState.QUEUED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .prompt("prompt")
                .headRef("head_ref")
                .baseRef("base_ref")
                .model("model")
                .usage(getTaskByIdResponseSessionUsage())
                .error(getTaskByIdResponseSessionError())
                .build();
    }

    public static GitHubGetTaskByIdResponseSessionError getTaskByIdResponseSessionError() {
        return GitHubGetTaskByIdResponseSessionErrorBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubGetTaskByIdResponseSessionOwner getTaskByIdResponseSessionOwner() {
        return GitHubGetTaskByIdResponseSessionOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponseSessionRepository getTaskByIdResponseSessionRepository() {
        return GitHubGetTaskByIdResponseSessionRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponseSessionUsage getTaskByIdResponseSessionUsage() {
        return GitHubGetTaskByIdResponseSessionUsageBuilder.builder()
                .type(GitHubGetTaskByIdResponseSessionUsageType.AI_CREDITS)
                .amount(1.5)
                .build();
    }

    public static GitHubGetTaskByIdResponseSessionUser getTaskByIdResponseSessionUser() {
        return GitHubGetTaskByIdResponseSessionUserBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByIdResponseUserCollaborator getTaskByIdResponseUserCollaborator() {
        return GitHubGetTaskByIdResponseUserCollaboratorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponse getTaskByRepoAndIdResponse() {
        return GitHubGetTaskByRepoAndIdResponseBuilder.builder()
                .id("id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .creator(getTaskByRepoAndIdResponseCreator())
                .creatorType(GitHubGetTaskByRepoAndIdResponseCreatorType.USER)
                .userCollaborators(List.of(getTaskByRepoAndIdResponseUserCollaborator()))
                .owner(getTaskByRepoAndIdResponseOwner())
                .repository(getTaskByRepoAndIdResponseRepository())
                .state(GitHubGetTaskByRepoAndIdResponseState.QUEUED)
                .sessionCount(1)
                .artifacts(List.of(getTaskByRepoAndIdResponseArtifact()))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customAgent(getTaskByRepoAndIdResponseCustomAgent())
                .sessions(List.of(getTaskByRepoAndIdResponseSession()))
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseArtifact getTaskByRepoAndIdResponseArtifact() {
        return GitHubGetTaskByRepoAndIdResponseArtifactBuilder.builder()
                .provider(GitHubGetTaskByRepoAndIdResponseArtifactProvider.GITHUB)
                .type(GitHubGetTaskByRepoAndIdResponseArtifactType.PULL)
                .data(getTaskByRepoAndIdResponseArtifactDataById())
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseArtifactDataById getTaskByRepoAndIdResponseArtifactDataById() {
        return GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder.builder()
                .id(3_000_000_000L)
                .globalId("global_id")
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseArtifactDataByRef getTaskByRepoAndIdResponseArtifactDataByRef() {
        return GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder.builder()
                .headRef("head_ref")
                .baseRef("base_ref")
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseCreator getTaskByRepoAndIdResponseCreator() {
        return GitHubGetTaskByRepoAndIdResponseCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseCustomAgent getTaskByRepoAndIdResponseCustomAgent() {
        return GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder.builder()
                .id("id")
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseOwner getTaskByRepoAndIdResponseOwner() {
        return GitHubGetTaskByRepoAndIdResponseOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseRepository getTaskByRepoAndIdResponseRepository() {
        return GitHubGetTaskByRepoAndIdResponseRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseSession getTaskByRepoAndIdResponseSession() {
        return GitHubGetTaskByRepoAndIdResponseSessionBuilder.builder()
                .id("id")
                .name("name")
                .user(getTaskByRepoAndIdResponseSessionUser())
                .owner(getTaskByRepoAndIdResponseSessionOwner())
                .repository(getTaskByRepoAndIdResponseSessionRepository())
                .taskId("task_id")
                .state(GitHubGetTaskByRepoAndIdResponseSessionState.QUEUED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .prompt("prompt")
                .headRef("head_ref")
                .baseRef("base_ref")
                .model("model")
                .usage(getTaskByRepoAndIdResponseSessionUsage())
                .error(getTaskByRepoAndIdResponseSessionError())
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionError getTaskByRepoAndIdResponseSessionError() {
        return GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionOwner getTaskByRepoAndIdResponseSessionOwner() {
        return GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionRepository getTaskByRepoAndIdResponseSessionRepository() {
        return GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionUsage getTaskByRepoAndIdResponseSessionUsage() {
        return GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder.builder()
                .type(GitHubGetTaskByRepoAndIdResponseSessionUsageType.AI_CREDITS)
                .amount(1.5)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseSessionUser getTaskByRepoAndIdResponseSessionUser() {
        return GitHubGetTaskByRepoAndIdResponseSessionUserBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubGetTaskByRepoAndIdResponseUserCollaborator getTaskByRepoAndIdResponseUserCollaborator() {
        return GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListTasksFilter listTasksFilter() {
        return GitHubListTasksFilterBuilder.builder()
                .sort(GitHubListTasksSort.UPDATED_AT)
                .direction(GitHubListTasksDirection.ASC)
                .state("state")
                .isArchived(true)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListTasksForRepoFilter listTasksForRepoFilter() {
        return GitHubListTasksForRepoFilterBuilder.builder()
                .sort(GitHubListTasksForRepoSort.UPDATED_AT)
                .direction(GitHubListTasksForRepoDirection.ASC)
                .state("state")
                .isArchived(true)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .creatorId(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubListTasksForRepoResponse listTasksForRepoResponse() {
        return GitHubListTasksForRepoResponseBuilder.builder()
                .tasks(List.of(listTasksForRepoTask()))
                .totalActiveCount(1)
                .totalArchivedCount(1)
                .build();
    }

    public static GitHubListTasksForRepoTask listTasksForRepoTask() {
        return GitHubListTasksForRepoTaskBuilder.builder()
                .id("id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .creator(listTasksForRepoTaskCreator())
                .creatorType(GitHubListTasksForRepoTaskCreatorType.USER)
                .userCollaborators(List.of(listTasksForRepoTaskUserCollaborator()))
                .owner(listTasksForRepoTaskOwner())
                .repository(listTasksForRepoTaskRepository())
                .state(GitHubListTasksForRepoTaskState.QUEUED)
                .sessionCount(1)
                .artifacts(List.of(listTasksForRepoTaskArtifact()))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customAgent(listTasksForRepoTaskCustomAgent())
                .build();
    }

    public static GitHubListTasksForRepoTaskArtifact listTasksForRepoTaskArtifact() {
        return GitHubListTasksForRepoTaskArtifactBuilder.builder()
                .provider(GitHubListTasksForRepoTaskArtifactProvider.GITHUB)
                .type(GitHubListTasksForRepoTaskArtifactType.PULL)
                .data(listTasksForRepoTaskArtifactDataById())
                .build();
    }

    public static GitHubListTasksForRepoTaskArtifactDataById listTasksForRepoTaskArtifactDataById() {
        return GitHubListTasksForRepoTaskArtifactDataByIdBuilder.builder()
                .id(3_000_000_000L)
                .globalId("global_id")
                .build();
    }

    public static GitHubListTasksForRepoTaskArtifactDataByRef listTasksForRepoTaskArtifactDataByRef() {
        return GitHubListTasksForRepoTaskArtifactDataByRefBuilder.builder()
                .headRef("head_ref")
                .baseRef("base_ref")
                .build();
    }

    public static GitHubListTasksForRepoTaskCreator listTasksForRepoTaskCreator() {
        return GitHubListTasksForRepoTaskCreatorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListTasksForRepoTaskCustomAgent listTasksForRepoTaskCustomAgent() {
        return GitHubListTasksForRepoTaskCustomAgentBuilder.builder().id("id").build();
    }

    public static GitHubListTasksForRepoTaskOwner listTasksForRepoTaskOwner() {
        return GitHubListTasksForRepoTaskOwnerBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListTasksForRepoTaskRepository listTasksForRepoTaskRepository() {
        return GitHubListTasksForRepoTaskRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListTasksForRepoTaskUserCollaborator listTasksForRepoTaskUserCollaborator() {
        return GitHubListTasksForRepoTaskUserCollaboratorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }

    public static GitHubListTasksResponse listTasksResponse() {
        return GitHubListTasksResponseBuilder.builder()
                .tasks(List.of(listTasksTask()))
                .totalActiveCount(1)
                .totalArchivedCount(1)
                .build();
    }

    public static GitHubListTasksTask listTasksTask() {
        return GitHubListTasksTaskBuilder.builder()
                .id("id")
                .url("url")
                .htmlUrl("html_url")
                .name("name")
                .creator(listTasksTaskCreator())
                .creatorType(GitHubListTasksTaskCreatorType.USER)
                .userCollaborators(List.of(listTasksTaskUserCollaborator()))
                .owner(listTasksTaskOwner())
                .repository(listTasksTaskRepository())
                .state(GitHubListTasksTaskState.QUEUED)
                .sessionCount(1)
                .artifacts(List.of(listTasksTaskArtifact()))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .customAgent(listTasksTaskCustomAgent())
                .build();
    }

    public static GitHubListTasksTaskArtifact listTasksTaskArtifact() {
        return GitHubListTasksTaskArtifactBuilder.builder()
                .provider(GitHubListTasksTaskArtifactProvider.GITHUB)
                .type(GitHubListTasksTaskArtifactType.PULL)
                .data(listTasksTaskArtifactDataById())
                .build();
    }

    public static GitHubListTasksTaskArtifactDataById listTasksTaskArtifactDataById() {
        return GitHubListTasksTaskArtifactDataByIdBuilder.builder()
                .id(3_000_000_000L)
                .globalId("global_id")
                .build();
    }

    public static GitHubListTasksTaskArtifactDataByRef listTasksTaskArtifactDataByRef() {
        return GitHubListTasksTaskArtifactDataByRefBuilder.builder()
                .headRef("head_ref")
                .baseRef("base_ref")
                .build();
    }

    public static GitHubListTasksTaskCreator listTasksTaskCreator() {
        return GitHubListTasksTaskCreatorBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitHubListTasksTaskCustomAgent listTasksTaskCustomAgent() {
        return GitHubListTasksTaskCustomAgentBuilder.builder().id("id").build();
    }

    public static GitHubListTasksTaskOwner listTasksTaskOwner() {
        return GitHubListTasksTaskOwnerBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitHubListTasksTaskRepository listTasksTaskRepository() {
        return GitHubListTasksTaskRepositoryBuilder.builder().id(3_000_000_000L).build();
    }

    public static GitHubListTasksTaskUserCollaborator listTasksTaskUserCollaborator() {
        return GitHubListTasksTaskUserCollaboratorBuilder.builder()
                .id(3_000_000_000L)
                .build();
    }
}
