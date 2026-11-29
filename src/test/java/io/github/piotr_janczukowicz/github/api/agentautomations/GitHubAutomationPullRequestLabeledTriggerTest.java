package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestLabeledTriggerTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestLabeledTriggerBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestLabeledTriggerBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestLabeledTriggerBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestLabeledTriggerBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestLabeledTriggerBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestLabeledTrigger value =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLabelsHasDuplicates() {
        final GitHubAutomationPullRequestLabeledTriggerBuilder builder =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .labels(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveLabelsNull_whenLabelsIsNull() {
        final GitHubAutomationPullRequestLabeledTrigger value =
                GitHubAutomationPullRequestLabeledTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestLabeledTrigger())
                        .labels(null)
                        .build();

        assertThat(value.labels()).isNull();
    }
}
