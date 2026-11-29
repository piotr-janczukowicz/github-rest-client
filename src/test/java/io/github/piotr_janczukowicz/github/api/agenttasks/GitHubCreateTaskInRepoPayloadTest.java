package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateTaskInRepoPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPromptIsNull() {
        final GitHubCreateTaskInRepoPayloadBuilder builder = GitHubCreateTaskInRepoPayloadBuilder.builder(
                        AgentTasksCatalogFixtures.createTaskInRepoPayload())
                .prompt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("prompt");
    }
}
