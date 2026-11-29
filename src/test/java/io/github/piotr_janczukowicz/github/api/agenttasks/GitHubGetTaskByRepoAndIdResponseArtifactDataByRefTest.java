package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseArtifactDataByRefTest {

    @Test
    void constructor_shouldRefuseNull_whenHeadRefIsNull() {
        final GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder builder =
                GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder.builder(
                                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifactDataByRef())
                        .headRef(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headRef");
    }

    @Test
    void constructor_shouldRefuseNull_whenBaseRefIsNull() {
        final GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder builder =
                GitHubGetTaskByRepoAndIdResponseArtifactDataByRefBuilder.builder(
                                AgentTasksCatalogFixtures.getTaskByRepoAndIdResponseArtifactDataByRef())
                        .baseRef(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("baseRef");
    }
}
