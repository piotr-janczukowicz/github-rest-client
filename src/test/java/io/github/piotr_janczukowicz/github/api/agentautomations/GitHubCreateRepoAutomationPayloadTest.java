package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateRepoAutomationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepoAutomationPayloadBuilder builder = GitHubCreateRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPromptIsNull() {
        final GitHubCreateRepoAutomationPayloadBuilder builder = GitHubCreateRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationPayload())
                .prompt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("prompt");
    }

    @Test
    void constructor_shouldRefuse_whenPromptIsTooLong() {
        final GitHubCreateRepoAutomationPayloadBuilder builder = GitHubCreateRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationPayload())
                .prompt("x".repeat(10_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPromptHasTheMaximumLength() {
        final GitHubCreateRepoAutomationPayloadBuilder builder = GitHubCreateRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationPayload())
                .prompt("x".repeat(10_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyTools_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateRepoAutomationPayload value = GitHubCreateRepoAutomationPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.createRepoAutomationPayload())
                .tools(source)
                .build();

        source.clear();

        assertThat(value.tools()).isEqualTo(List.of("item-0"));
    }
}
