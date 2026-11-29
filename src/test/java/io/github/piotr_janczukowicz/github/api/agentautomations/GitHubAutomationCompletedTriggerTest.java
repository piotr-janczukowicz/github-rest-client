package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationCompletedTriggerTest {

    @Test
    void constructor_shouldRefuseNull_whenAutomationIdsIsNull() {
        final GitHubAutomationCompletedTriggerBuilder builder = GitHubAutomationCompletedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationCompletedTrigger())
                .automationIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("automationIds");
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooFewItems() {
        final GitHubAutomationCompletedTriggerBuilder builder = GitHubAutomationCompletedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationCompletedTrigger())
                .automationIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooManyItems() {
        final GitHubAutomationCompletedTriggerBuilder builder = GitHubAutomationCompletedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationCompletedTrigger())
                .automationIds(List.of("item-0", "item-1", "item-2", "item-3"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasDuplicates() {
        final GitHubAutomationCompletedTriggerBuilder builder = GitHubAutomationCompletedTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationCompletedTrigger())
                .automationIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }
}
