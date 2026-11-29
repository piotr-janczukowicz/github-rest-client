package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIssueLabeledTriggerTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationIssueLabeledTriggerBuilder builder = GitHubAutomationIssueLabeledTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueLabeledTrigger())
                .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationIssueLabeledTriggerBuilder builder = GitHubAutomationIssueLabeledTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueLabeledTrigger())
                .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasDuplicates() {
        final GitHubAutomationIssueLabeledTriggerBuilder builder = GitHubAutomationIssueLabeledTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueLabeledTrigger())
                .labels(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveLabelsNull_whenLabelsIsNull() {
        final GitHubAutomationIssueLabeledTrigger value = GitHubAutomationIssueLabeledTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueLabeledTrigger())
                .labels(null)
                .build();

        assertThat(value.labels()).isNull();
    }
}
