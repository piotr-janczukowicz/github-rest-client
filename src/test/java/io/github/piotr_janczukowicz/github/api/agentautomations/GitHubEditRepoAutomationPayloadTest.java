package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEditRepoAutomationPayloadTest {

    @Test
    void constructor_shouldRefuse_whenPromptIsTooLong() {
        final GitHubEditRepoAutomationPayloadBuilder builder = GitHubEditRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.editRepoAutomationPayload())
                .prompt("x".repeat(10_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPromptHasTheMaximumLength() {
        final GitHubEditRepoAutomationPayloadBuilder builder = GitHubEditRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.editRepoAutomationPayload())
                .prompt("x".repeat(10_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyTools_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubEditRepoAutomationPayload value = GitHubEditRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.editRepoAutomationPayload())
                .tools(source)
                .build();

        source.clear();

        assertThat(value.tools()).isEqualTo(List.of("item-0"));
    }
}
