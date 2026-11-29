package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIntervalTriggerTest {

    @Test
    void constructor_shouldRefuseNull_whenCadenceIsNull() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .cadence(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cadence");
    }

    @Test
    void constructor_shouldRefuse_whenCadenceHasTooFewItems() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .cadence(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenHourUtcIsBelowTheMinimum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .hourUtc(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenHourUtcIsTheMinimum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .hourUtc(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenHourUtcIsAboveTheMaximum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .hourUtc(24);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenHourUtcIsTheMaximum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .hourUtc(23);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDayOfWeekIsBelowTheMinimum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .dayOfWeek(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDayOfWeekIsTheMinimum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .dayOfWeek(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDayOfWeekIsAboveTheMaximum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .dayOfWeek(7);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDayOfWeekIsTheMaximum() {
        final GitHubAutomationIntervalTriggerBuilder builder = GitHubAutomationIntervalTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTrigger())
                .dayOfWeek(6);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
