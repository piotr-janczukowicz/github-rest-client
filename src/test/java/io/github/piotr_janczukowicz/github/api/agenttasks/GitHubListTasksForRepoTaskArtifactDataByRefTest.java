package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListTasksForRepoTaskArtifactDataByRefTest {

    @Test
    void constructor_shouldRefuseNull_whenHeadRefIsNull() {
        final GitHubListTasksForRepoTaskArtifactDataByRefBuilder builder =
                GitHubListTasksForRepoTaskArtifactDataByRefBuilder.builder(
                                AgentTasksCatalogFixtures.listTasksForRepoTaskArtifactDataByRef())
                        .headRef(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headRef");
    }

    @Test
    void constructor_shouldRefuseNull_whenBaseRefIsNull() {
        final GitHubListTasksForRepoTaskArtifactDataByRefBuilder builder =
                GitHubListTasksForRepoTaskArtifactDataByRefBuilder.builder(
                                AgentTasksCatalogFixtures.listTasksForRepoTaskArtifactDataByRef())
                        .baseRef(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("baseRef");
    }
}
