package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIssueLabeledTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationIssueLabeledTriggerPayloadBuilder builder =
                GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationIssueLabeledTriggerPayloadBuilder builder =
                GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasDuplicates() {
        final GitHubAutomationIssueLabeledTriggerPayloadBuilder builder =
                GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload())
                        .labels(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveLabelsNull_whenLabelsIsNull() {
        final GitHubAutomationIssueLabeledTriggerPayload value =
                GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload())
                        .labels(null)
                        .build();

        assertThat(value.labels()).isNull();
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationIssueLabeledTriggerPayload value =
                GitHubAutomationIssueLabeledTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueLabeledTriggerPayload())
                        .labels(source)
                        .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }
}
