package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationWorkflowRunTriggerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowsIsNull() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .workflows(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflows");
    }

    @Test
    void constructor_shouldRefuse_whenWorkflowsHasTooFewItems() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .workflows(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenWorkflowsHasATooShortItem() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .workflows(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkflowsItemsFitTheirLimits() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .workflows(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyWorkflows_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationWorkflowRunTriggerPayload value =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .workflows(source)
                        .build();

        source.clear();

        assertThat(value.workflows()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenConclusionsIsNull() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .conclusions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("conclusions");
    }

    @Test
    void constructor_shouldRefuse_whenConclusionsHasTooFewItems() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .conclusions(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenConclusionsHasTooManyItems() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .conclusions(List.of(
                                GitHubAutomationWorkflowRunConclusionInput.FAILURE,
                                GitHubAutomationWorkflowRunConclusionInput.FAILURE));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyConclusions_whenSourceChanges() {
        final List<GitHubAutomationWorkflowRunConclusionInput> source =
                new ArrayList<>(List.of(GitHubAutomationWorkflowRunConclusionInput.FAILURE));
        final GitHubAutomationWorkflowRunTriggerPayload value =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .conclusions(source)
                        .build();

        source.clear();

        assertThat(value.conclusions()).isEqualTo(List.of(GitHubAutomationWorkflowRunConclusionInput.FAILURE));
    }

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationWorkflowRunTriggerPayloadBuilder builder =
                GitHubAutomationWorkflowRunTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationWorkflowRunTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
