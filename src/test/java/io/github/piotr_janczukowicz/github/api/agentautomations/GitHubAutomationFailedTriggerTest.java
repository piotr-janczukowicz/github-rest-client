package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationFailedTriggerTest {

    @Test
    void constructor_shouldRefuseNull_whenAutomationIdsIsNull() {
        final GitHubAutomationFailedTriggerBuilder builder = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .automationIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("automationIds");
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooFewItems() {
        final GitHubAutomationFailedTriggerBuilder builder = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .automationIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooManyItems() {
        final GitHubAutomationFailedTriggerBuilder builder = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .automationIds(List.of("item-0", "item-1", "item-2", "item-3"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasDuplicates() {
        final GitHubAutomationFailedTriggerBuilder builder = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .automationIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenReasonsHasTooFewItems() {
        final GitHubAutomationFailedTriggerBuilder builder = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .reasons(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenReasonsHasTooManyItems() {
        final GitHubAutomationFailedTriggerBuilder builder = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .reasons(List.of(
                        GitHubAutomationFailedReason.REPORTED,
                        GitHubAutomationFailedReason.REPORTED,
                        GitHubAutomationFailedReason.REPORTED,
                        GitHubAutomationFailedReason.REPORTED));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveReasonsNull_whenReasonsIsNull() {
        final GitHubAutomationFailedTrigger value = GitHubAutomationFailedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTrigger())
                .reasons(null)
                .build();

        assertThat(value.reasons()).isNull();
    }
}
