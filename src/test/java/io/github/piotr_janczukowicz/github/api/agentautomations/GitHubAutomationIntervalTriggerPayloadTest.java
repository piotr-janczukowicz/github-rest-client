package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIntervalTriggerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCadenceIsNull() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .cadence(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cadence");
    }

    @Test
    void constructor_shouldRefuse_whenCadenceHasTooFewItems() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .cadence(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyCadence_whenSourceChanges() {
        final List<GitHubAutomationIntervalCadenceInput> source =
                new ArrayList<>(List.of(GitHubAutomationIntervalCadenceInput.HOURLY));
        final GitHubAutomationIntervalTriggerPayload value = GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                .cadence(source)
                .build();

        source.clear();

        assertThat(value.cadence()).isEqualTo(List.of(GitHubAutomationIntervalCadenceInput.HOURLY));
    }

    @Test
    void constructor_shouldRefuse_whenHourUtcIsBelowTheMinimum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .hourUtc(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenHourUtcIsTheMinimum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .hourUtc(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenHourUtcIsAboveTheMaximum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .hourUtc(24);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenHourUtcIsTheMaximum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .hourUtc(23);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDayOfWeekIsBelowTheMinimum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .dayOfWeek(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDayOfWeekIsTheMinimum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .dayOfWeek(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDayOfWeekIsAboveTheMaximum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .dayOfWeek(7);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDayOfWeekIsTheMaximum() {
        final GitHubAutomationIntervalTriggerPayloadBuilder builder =
                GitHubAutomationIntervalTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationIntervalTriggerPayload())
                        .dayOfWeek(6);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
