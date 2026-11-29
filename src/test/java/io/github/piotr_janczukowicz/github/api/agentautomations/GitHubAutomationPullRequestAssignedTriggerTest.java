package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestAssignedTriggerTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestAssignedTrigger value =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasTooFewItems() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .assignees(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasDuplicates() {
        final GitHubAutomationPullRequestAssignedTriggerBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .assignees(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAssigneesNull_whenAssigneesIsNull() {
        final GitHubAutomationPullRequestAssignedTrigger value =
                GitHubAutomationPullRequestAssignedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTrigger())
                        .assignees(null)
                        .build();

        assertThat(value.assignees()).isNull();
    }
}
