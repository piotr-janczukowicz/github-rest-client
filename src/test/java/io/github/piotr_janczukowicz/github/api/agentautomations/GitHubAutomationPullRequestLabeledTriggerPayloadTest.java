package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestLabeledTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestLabeledTriggerPayload value =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldCopyPaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestLabeledTriggerPayload value =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .paths(source)
                        .build();

        source.clear();

        assertThat(value.paths()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasDuplicates() {
        final GitHubAutomationPullRequestLabeledTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .labels(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveLabelsNull_whenLabelsIsNull() {
        final GitHubAutomationPullRequestLabeledTriggerPayload value =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .labels(null)
                        .build();

        assertThat(value.labels()).isNull();
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestLabeledTriggerPayload value =
                GitHubAutomationPullRequestLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTriggerPayload())
                        .labels(source)
                        .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }
}
