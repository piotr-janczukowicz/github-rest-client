package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIssueAssignedTriggerTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationIssueAssignedTriggerBuilder builder = GitHubAutomationIssueAssignedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger())
                .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationIssueAssignedTriggerBuilder builder = GitHubAutomationIssueAssignedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger())
                .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasTooFewItems() {
        final GitHubAutomationIssueAssignedTriggerBuilder builder = GitHubAutomationIssueAssignedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger())
                .assignees(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasDuplicates() {
        final GitHubAutomationIssueAssignedTriggerBuilder builder = GitHubAutomationIssueAssignedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger())
                .assignees(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAssigneesNull_whenAssigneesIsNull() {
        final GitHubAutomationIssueAssignedTrigger value = GitHubAutomationIssueAssignedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueAssignedTrigger())
                .assignees(null)
                .build();

        assertThat(value.assignees()).isNull();
    }
}
