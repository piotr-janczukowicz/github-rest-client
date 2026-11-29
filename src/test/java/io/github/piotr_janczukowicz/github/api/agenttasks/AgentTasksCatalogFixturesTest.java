package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentTasksCatalogFixturesTest {

    @Test
    void createTaskInRepoPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoPayload fixture = AgentTasksCatalogFixtures.createTaskInRepoPayload();

        assertThat(GitHubCreateTaskInRepoPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponse_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponse fixture = AgentTasksCatalogFixtures.createTaskInRepoResponse();

        assertThat(GitHubCreateTaskInRepoResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseArtifact_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseArtifact fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseArtifact();

        assertThat(GitHubCreateTaskInRepoResponseArtifactBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseArtifactDataById_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseArtifactDataById fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseArtifactDataById();

        assertThat(GitHubCreateTaskInRepoResponseArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseArtifactDataByRef_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseArtifactDataByRef();

        assertThat(GitHubCreateTaskInRepoResponseArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseCreator_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseCreator fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseCreator();

        assertThat(GitHubCreateTaskInRepoResponseCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseCustomAgent fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseCustomAgent();

        assertThat(GitHubCreateTaskInRepoResponseCustomAgentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseOwner_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseOwner fixture = AgentTasksCatalogFixtures.createTaskInRepoResponseOwner();

        assertThat(GitHubCreateTaskInRepoResponseOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseRepository_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseRepository fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseRepository();

        assertThat(GitHubCreateTaskInRepoResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createTaskInRepoResponseUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubCreateTaskInRepoResponseUserCollaborator fixture =
                AgentTasksCatalogFixtures.createTaskInRepoResponseUserCollaborator();

        assertThat(GitHubCreateTaskInRepoResponseUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponse fixture = AgentTasksCatalogFixtures.getTaskByIdResponse();

        assertThat(GitHubGetTaskByIdResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseArtifact_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseArtifact fixture = AgentTasksCatalogFixtures.getTaskByIdResponseArtifact();

        assertThat(GitHubGetTaskByIdResponseArtifactBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseArtifactDataById_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseArtifactDataById fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseArtifactDataById();

        assertThat(GitHubGetTaskByIdResponseArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseArtifactDataByRef_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseArtifactDataByRef();

        assertThat(GitHubGetTaskByIdResponseArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseCreator_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseCreator fixture = AgentTasksCatalogFixtures.getTaskByIdResponseCreator();

        assertThat(GitHubGetTaskByIdResponseCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseCustomAgent fixture = AgentTasksCatalogFixtures.getTaskByIdResponseCustomAgent();

        assertThat(GitHubGetTaskByIdResponseCustomAgentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseOwner_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseOwner fixture = AgentTasksCatalogFixtures.getTaskByIdResponseOwner();

        assertThat(GitHubGetTaskByIdResponseOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseRepository_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseRepository fixture = AgentTasksCatalogFixtures.getTaskByIdResponseRepository();

        assertThat(GitHubGetTaskByIdResponseRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseSession_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseSession fixture = AgentTasksCatalogFixtures.getTaskByIdResponseSession();

        assertThat(GitHubGetTaskByIdResponseSessionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseSessionError_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseSessionError fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionError();

        assertThat(GitHubGetTaskByIdResponseSessionErrorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseSessionOwner_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseSessionOwner fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionOwner();

        assertThat(GitHubGetTaskByIdResponseSessionOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseSessionRepository_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseSessionRepository fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionRepository();

        assertThat(GitHubGetTaskByIdResponseSessionRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseSessionUsage_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseSessionUsage fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseSessionUsage();

        assertThat(GitHubGetTaskByIdResponseSessionUsageBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseSessionUser_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseSessionUser fixture = AgentTasksCatalogFixtures.getTaskByIdResponseSessionUser();

        assertThat(GitHubGetTaskByIdResponseSessionUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByIdResponseUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByIdResponseUserCollaborator fixture =
                AgentTasksCatalogFixtures.getTaskByIdResponseUserCollaborator();

        assertThat(GitHubGetTaskByIdResponseUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponse fixture = AgentTasksCatalogFixtures.getTaskByRepoAndIdResponse();

        assertThat(GitHubGetTaskByRepoAndIdResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseArtifact_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseArtifact fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifact();

        assertThat(GitHubGetTaskByRepoAndIdResponseArtifactBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseArtifactDataById_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseArtifactDataById fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifactDataById();

        assertThat(GitHubGetTaskByRepoAndIdResponseArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseArtifactDataByRef_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifactDataByRef();

        assertThat(GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseCreator_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseCreator fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseCreator();

        assertThat(GitHubGetTaskByRepoAndIdResponseCreatorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseCustomAgent fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseCustomAgent();

        assertThat(GitHubGetTaskByRepoAndIdResponseCustomAgentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseOwner_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseOwner fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseOwner();

        assertThat(GitHubGetTaskByRepoAndIdResponseOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseRepository_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseRepository fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseRepository();

        assertThat(GitHubGetTaskByRepoAndIdResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseSession_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseSession fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSession();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseSessionError_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseSessionError fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionError();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionErrorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseSessionOwner_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseSessionOwner fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionOwner();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionOwnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseSessionRepository_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseSessionRepository fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionRepository();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseSessionUsage_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseSessionUsage fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionUsage();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionUsageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseSessionUser_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseSessionUser fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseSessionUser();

        assertThat(GitHubGetTaskByRepoAndIdResponseSessionUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getTaskByRepoAndIdResponseUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubGetTaskByRepoAndIdResponseUserCollaborator fixture =
                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseUserCollaborator();

        assertThat(GitHubGetTaskByRepoAndIdResponseUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksFilter_shouldEqualItsBuilderCopy() {
        final GitHubListTasksFilter fixture = AgentTasksCatalogFixtures.listTasksFilter();

        assertThat(GitHubListTasksFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoFilter fixture = AgentTasksCatalogFixtures.listTasksForRepoFilter();

        assertThat(GitHubListTasksForRepoFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoResponse_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoResponse fixture = AgentTasksCatalogFixtures.listTasksForRepoResponse();

        assertThat(GitHubListTasksForRepoResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTask_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTask fixture = AgentTasksCatalogFixtures.listTasksForRepoTask();

        assertThat(GitHubListTasksForRepoTaskBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskArtifact_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskArtifact fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskArtifact();

        assertThat(GitHubListTasksForRepoTaskArtifactBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskArtifactDataById_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskArtifactDataById fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskArtifactDataById();

        assertThat(GitHubListTasksForRepoTaskArtifactDataByIdBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskArtifactDataByRef_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskArtifactDataByRef fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskArtifactDataByRef();

        assertThat(GitHubListTasksForRepoTaskArtifactDataByRefBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskCreator_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskCreator fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskCreator();

        assertThat(GitHubListTasksForRepoTaskCreatorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskCustomAgent fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskCustomAgent();

        assertThat(GitHubListTasksForRepoTaskCustomAgentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskOwner_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskOwner fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskOwner();

        assertThat(GitHubListTasksForRepoTaskOwnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskRepository_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskRepository fixture = AgentTasksCatalogFixtures.listTasksForRepoTaskRepository();

        assertThat(GitHubListTasksForRepoTaskRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksForRepoTaskUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubListTasksForRepoTaskUserCollaborator fixture =
                AgentTasksCatalogFixtures.listTasksForRepoTaskUserCollaborator();

        assertThat(GitHubListTasksForRepoTaskUserCollaboratorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksResponse_shouldEqualItsBuilderCopy() {
        final GitHubListTasksResponse fixture = AgentTasksCatalogFixtures.listTasksResponse();

        assertThat(GitHubListTasksResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksTask_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTask fixture = AgentTasksCatalogFixtures.listTasksTask();

        assertThat(GitHubListTasksTaskBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksTaskArtifact_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskArtifact fixture = AgentTasksCatalogFixtures.listTasksTaskArtifact();

        assertThat(GitHubListTasksTaskArtifactBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksTaskArtifactDataById_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskArtifactDataById fixture = AgentTasksCatalogFixtures.listTasksTaskArtifactDataById();

        assertThat(GitHubListTasksTaskArtifactDataByIdBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksTaskArtifactDataByRef_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskArtifactDataByRef fixture = AgentTasksCatalogFixtures.listTasksTaskArtifactDataByRef();

        assertThat(GitHubListTasksTaskArtifactDataByRefBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksTaskCreator_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskCreator fixture = AgentTasksCatalogFixtures.listTasksTaskCreator();

        assertThat(GitHubListTasksTaskCreatorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksTaskCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskCustomAgent fixture = AgentTasksCatalogFixtures.listTasksTaskCustomAgent();

        assertThat(GitHubListTasksTaskCustomAgentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksTaskOwner_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskOwner fixture = AgentTasksCatalogFixtures.listTasksTaskOwner();

        assertThat(GitHubListTasksTaskOwnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listTasksTaskRepository_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskRepository fixture = AgentTasksCatalogFixtures.listTasksTaskRepository();

        assertThat(GitHubListTasksTaskRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listTasksTaskUserCollaborator_shouldEqualItsBuilderCopy() {
        final GitHubListTasksTaskUserCollaborator fixture = AgentTasksCatalogFixtures.listTasksTaskUserCollaborator();

        assertThat(GitHubListTasksTaskUserCollaboratorBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
