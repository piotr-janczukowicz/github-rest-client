package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIssueAssignedTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationIssueAssignedTriggerPayloadBuilder builder =
                GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationIssueAssignedTriggerPayloadBuilder builder =
                GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasTooFewItems() {
        final GitHubAutomationIssueAssignedTriggerPayloadBuilder builder =
                GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload())
                        .assignees(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasDuplicates() {
        final GitHubAutomationIssueAssignedTriggerPayloadBuilder builder =
                GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload())
                        .assignees(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAssigneesNull_whenAssigneesIsNull() {
        final GitHubAutomationIssueAssignedTriggerPayload value =
                GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload())
                        .assignees(null)
                        .build();

        assertThat(value.assignees()).isNull();
    }

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationIssueAssignedTriggerPayload value =
                GitHubAutomationIssueAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIssueAssignedTriggerPayload())
                        .assignees(source)
                        .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of("item-0"));
    }
}
