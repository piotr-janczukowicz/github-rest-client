package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestTriggerPayload value =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldCopyPaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestTriggerPayload value =
                GitHubAutomationPullRequestTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestTriggerPayload())
                        .paths(source)
                        .build();

        source.clear();

        assertThat(value.paths()).isEqualTo(List.of("item-0"));
    }
}
