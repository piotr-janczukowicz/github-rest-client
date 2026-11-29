package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationCompletedTriggerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAutomationIdsIsNull() {
        final GitHubAutomationCompletedTriggerPayloadBuilder builder =
                GitHubAutomationCompletedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload())
                        .automationIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("automationIds");
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooFewItems() {
        final GitHubAutomationCompletedTriggerPayloadBuilder builder =
                GitHubAutomationCompletedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload())
                        .automationIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooManyItems() {
        final GitHubAutomationCompletedTriggerPayloadBuilder builder =
                GitHubAutomationCompletedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload())
                        .automationIds(List.of("item-0", "item-1", "item-2", "item-3"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasDuplicates() {
        final GitHubAutomationCompletedTriggerPayloadBuilder builder =
                GitHubAutomationCompletedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload())
                        .automationIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyAutomationIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationCompletedTriggerPayload value = GitHubAutomationCompletedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationCompletedTriggerPayload())
                .automationIds(source)
                .build();

        source.clear();

        assertThat(value.automationIds()).isEqualTo(List.of("item-0"));
    }
}
