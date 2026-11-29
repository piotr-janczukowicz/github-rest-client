package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestAssignedTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestAssignedTriggerPayload value =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldCopyPaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestAssignedTriggerPayload value =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .paths(source)
                        .build();

        source.clear();

        assertThat(value.paths()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasTooFewItems() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .assignees(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAssigneesHasDuplicates() {
        final GitHubAutomationPullRequestAssignedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .assignees(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAssigneesNull_whenAssigneesIsNull() {
        final GitHubAutomationPullRequestAssignedTriggerPayload value =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .assignees(null)
                        .build();

        assertThat(value.assignees()).isNull();
    }

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestAssignedTriggerPayload value =
                GitHubAutomationPullRequestAssignedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestAssignedTriggerPayload())
                        .assignees(source)
                        .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of("item-0"));
    }
}
