package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationWorkflowRunTriggerTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowsIsNull() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .workflows(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflows");
    }

    @Test
    void constructor_shouldRefuse_whenWorkflowsHasTooFewItems() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .workflows(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenWorkflowsHasATooShortItem() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .workflows(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkflowsItemsFitTheirLimits() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .workflows(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenConclusionsIsNull() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .conclusions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("conclusions");
    }

    @Test
    void constructor_shouldRefuse_whenConclusionsHasTooFewItems() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .conclusions(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenConclusionsHasTooManyItems() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .conclusions(List.of(
                        GitHubAutomationWorkflowRunConclusion.FAILURE, GitHubAutomationWorkflowRunConclusion.FAILURE));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationWorkflowRunTriggerBuilder builder = GitHubAutomationWorkflowRunTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationWorkflowRunTrigger())
                .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
