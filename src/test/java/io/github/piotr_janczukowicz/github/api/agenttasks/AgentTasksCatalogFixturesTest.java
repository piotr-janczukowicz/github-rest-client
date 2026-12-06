package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentTasksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoPayloadIsCopied() {
        final GitHubCreateTaskInRepoPayload fixture = AgentTasksCatalogFixtures.createTaskInRepoPayload();

        assertThat(GitHubCreateTaskInRepoPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseIsCopied() {
        final GitHubCreateTaskInRepoResponse fixture = AgentTasksCatalogFixtures.createTaskInRepoResponse();

        assertThat(GitHubCreateTaskInRepoResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseArtifactIsCopied() {
        final GitHubCreateTaskInRepoResponseArtifact fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseArtifact();

        assertThat(GitHubCreateTaskInRepoResponseArtifactBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseArtifactDataByIdIsCopied() {
        final GitHubCreateTaskInRepoResponseArtifactDataById fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseArtifactDataById();

        assertThat(GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseArtifactDataByRefIsCopied() {
        final GitHubCreateTaskInRepoResponseArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseArtifactDataByRef();

        assertThat(GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseCreatorIsCopied() {
        final GitHubCreateTaskInRepoResponseCreator fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseCreator();

        assertThat(GitHubCreateTaskInRepoResponseCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseCustomAgentIsCopied() {
        final GitHubCreateTaskInRepoResponseCustomAgent fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseCustomAgent();

        assertThat(GitHubCreateTaskInRepoResponseCustomAgentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseOwnerIsCopied() {
        final GitHubCreateTaskInRepoResponseOwner fixture = AgentTasksCatalogFixtures.createTaskInRepoResponseOwner();

        assertThat(GitHubCreateTaskInRepoResponseOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseRepositoryIsCopied() {
        final GitHubCreateTaskInRepoResponseRepository fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseRepository();

        assertThat(GitHubCreateTaskInRepoResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTaskInRepoResponseUserCollaboratorIsCopied() {
        final GitHubCreateTaskInRepoResponseUserCollaborator fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseUserCollaborator();

        assertThat(GitHubCreateTaskInRepoResponseUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseIsCopied() {
        final GitHubGetTaskByIdResponse fixture = AgentTasksCatalogFixtures.getTaskByIdResponse();

        assertThat(GitHubGetTaskByIdResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseArtifactIsCopied() {
        final GitHubGetTaskByIdResponseArtifact fixture = AgentTasksCatalogFixtures.getTaskByIdResponseArtifact();

        assertThat(GitHubGetTaskByIdResponseArtifactBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseArtifactDataByIdIsCopied() {
        final GitHubGetTaskByIdResponseArtifactDataById fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseArtifactDataById();

        assertThat(GitHubGetTaskByIdResponseArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseArtifactDataByRefIsCopied() {
        final GitHubGetTaskByIdResponseArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseArtifactDataByRef();

        assertThat(GitHubGetTaskByIdResponseArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseCreatorIsCopied() {
        final GitHubGetTaskByIdResponseCreator fixture = AgentTasksCatalogFixtures.getTaskByIdResponseCreator();

        assertThat(GitHubGetTaskByIdResponseCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseCustomAgentIsCopied() {
        final GitHubGetTaskByIdResponseCustomAgent fixture = AgentTasksCatalogFixtures.getTaskByIdResponseCustomAgent();

        assertThat(GitHubGetTaskByIdResponseCustomAgentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseOwnerIsCopied() {
        final GitHubGetTaskByIdResponseOwner fixture = AgentTasksCatalogFixtures.getTaskByIdResponseOwner();

        assertThat(GitHubGetTaskByIdResponseOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseRepositoryIsCopied() {
        final GitHubGetTaskByIdResponseRepository fixture = AgentTasksCatalogFixtures.getTaskByIdResponseRepository();

        assertThat(GitHubGetTaskByIdResponseRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseSessionIsCopied() {
        final GitHubGetTaskByIdResponseSession fixture = AgentTasksCatalogFixtures.getTaskByIdResponseSession();

        assertThat(GitHubGetTaskByIdResponseSessionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseSessionErrorIsCopied() {
        final GitHubGetTaskByIdResponseSessionError fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionError();

        assertThat(GitHubGetTaskByIdResponseSessionErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseSessionOwnerIsCopied() {
        final GitHubGetTaskByIdResponseSessionOwner fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionOwner();

        assertThat(GitHubGetTaskByIdResponseSessionOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseSessionRepositoryIsCopied() {
        final GitHubGetTaskByIdResponseSessionRepository fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionRepository();

        assertThat(GitHubGetTaskByIdResponseSessionRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseSessionUsageIsCopied() {
        final GitHubGetTaskByIdResponseSessionUsage fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionUsage();

        assertThat(GitHubGetTaskByIdResponseSessionUsageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseSessionUserIsCopied() {
        final GitHubGetTaskByIdResponseSessionUser fixture = AgentTasksCatalogFixtures.getTaskByIdResponseSessionUser();

        assertThat(GitHubGetTaskByIdResponseSessionUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByIdResponseUserCollaboratorIsCopied() {
        final GitHubGetTaskByIdResponseUserCollaborator fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseUserCollaborator();

        assertThat(GitHubGetTaskByIdResponseUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseIsCopied() {
        final GitHubGetTaskByRepoAndIdResponse fixture = AgentTasksCatalogFixtures.getTaskByRepoAndIdResponse();

        assertThat(GitHubGetTaskByRepoAndIdResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseArtifactIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseArtifact fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifact();

        assertThat(GitHubGetTaskByRepoAndIdResponseArtifactBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseArtifactDataByIdIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseArtifactDataById fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifactDataById();

        assertThat(GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseArtifactDataByRefIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifactDataByRef();

        assertThat(GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseCreatorIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseCreator fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseCreator();

        assertThat(GitHubGetTaskByRepoAndIdResponseCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseCustomAgentIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseCustomAgent fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseCustomAgent();

        assertThat(GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseOwnerIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseOwner fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseOwner();

        assertThat(GitHubGetTaskByRepoAndIdResponseOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseRepositoryIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseRepository fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseRepository();

        assertThat(GitHubGetTaskByRepoAndIdResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseSessionIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseSession fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSession();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseSessionErrorIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseSessionError fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionError();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseSessionOwnerIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseSessionOwner fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionOwner();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseSessionRepositoryIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseSessionRepository fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionRepository();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseSessionUsageIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseSessionUsage fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionUsage();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseSessionUserIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseSessionUser fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionUser();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTaskByRepoAndIdResponseUserCollaboratorIsCopied() {
        final GitHubGetTaskByRepoAndIdResponseUserCollaborator fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseUserCollaborator();

        assertThat(GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksFilterIsCopied() {
        final GitHubListTasksFilter fixture = AgentTasksCatalogFixtures.listTasksFilter();

        assertThat(GitHubListTasksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoFilterIsCopied() {
        final GitHubListTasksForRepoFilter fixture = AgentTasksCatalogFixtures.listTasksForRepoFilter();

        assertThat(GitHubListTasksForRepoFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoResponseIsCopied() {
        final GitHubListTasksForRepoResponse fixture = AgentTasksCatalogFixtures.listTasksForRepoResponse();

        assertThat(GitHubListTasksForRepoResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskIsCopied() {
        final GitHubListTasksForRepoTask fixture = AgentTasksCatalogFixtures.listTasksForRepoTask();

        assertThat(GitHubListTasksForRepoTaskBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskArtifactIsCopied() {
        final GitHubListTasksForRepoTaskArtifact fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskArtifact();

        assertThat(GitHubListTasksForRepoTaskArtifactBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskArtifactDataByIdIsCopied() {
        final GitHubListTasksForRepoTaskArtifactDataById fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskArtifactDataById();

        assertThat(GitHubListTasksForRepoTaskArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskArtifactDataByRefIsCopied() {
        final GitHubListTasksForRepoTaskArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskArtifactDataByRef();

        assertThat(GitHubListTasksForRepoTaskArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskCreatorIsCopied() {
        final GitHubListTasksForRepoTaskCreator fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskCreator();

        assertThat(GitHubListTasksForRepoTaskCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskCustomAgentIsCopied() {
        final GitHubListTasksForRepoTaskCustomAgent fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskCustomAgent();

        assertThat(GitHubListTasksForRepoTaskCustomAgentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskOwnerIsCopied() {
        final GitHubListTasksForRepoTaskOwner fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskOwner();

        assertThat(GitHubListTasksForRepoTaskOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskRepositoryIsCopied() {
        final GitHubListTasksForRepoTaskRepository fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskRepository();

        assertThat(GitHubListTasksForRepoTaskRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksForRepoTaskUserCollaboratorIsCopied() {
        final GitHubListTasksForRepoTaskUserCollaborator fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskUserCollaborator();

        assertThat(GitHubListTasksForRepoTaskUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksResponseIsCopied() {
        final GitHubListTasksResponse fixture = AgentTasksCatalogFixtures.listTasksResponse();

        assertThat(GitHubListTasksResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskIsCopied() {
        final GitHubListTasksTask fixture = AgentTasksCatalogFixtures.listTasksTask();

        assertThat(GitHubListTasksTaskBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskArtifactIsCopied() {
        final GitHubListTasksTaskArtifact fixture = AgentTasksCatalogFixtures.listTasksTaskArtifact();

        assertThat(GitHubListTasksTaskArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskArtifactDataByIdIsCopied() {
        final GitHubListTasksTaskArtifactDataById fixture = AgentTasksCatalogFixtures.listTasksTaskArtifactDataById();

        assertThat(GitHubListTasksTaskArtifactDataByIdBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskArtifactDataByRefIsCopied() {
        final GitHubListTasksTaskArtifactDataByRef fixture = AgentTasksCatalogFixtures.listTasksTaskArtifactDataByRef();

        assertThat(GitHubListTasksTaskArtifactDataByRefBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskCreatorIsCopied() {
        final GitHubListTasksTaskCreator fixture = AgentTasksCatalogFixtures.listTasksTaskCreator();

        assertThat(GitHubListTasksTaskCreatorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskCustomAgentIsCopied() {
        final GitHubListTasksTaskCustomAgent fixture = AgentTasksCatalogFixtures.listTasksTaskCustomAgent();

        assertThat(GitHubListTasksTaskCustomAgentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskOwnerIsCopied() {
        final GitHubListTasksTaskOwner fixture = AgentTasksCatalogFixtures.listTasksTaskOwner();

        assertThat(GitHubListTasksTaskOwnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskRepositoryIsCopied() {
        final GitHubListTasksTaskRepository fixture = AgentTasksCatalogFixtures.listTasksTaskRepository();

        assertThat(GitHubListTasksTaskRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTasksTaskUserCollaboratorIsCopied() {
        final GitHubListTasksTaskUserCollaborator fixture = AgentTasksCatalogFixtures.listTasksTaskUserCollaborator();

        assertThat(GitHubListTasksTaskUserCollaboratorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
