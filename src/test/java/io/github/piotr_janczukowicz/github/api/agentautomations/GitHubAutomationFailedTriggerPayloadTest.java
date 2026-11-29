package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationFailedTriggerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAutomationIdsIsNull() {
        final GitHubAutomationFailedTriggerPayloadBuilder builder = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .automationIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("automationIds");
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooFewItems() {
        final GitHubAutomationFailedTriggerPayloadBuilder builder = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .automationIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasTooManyItems() {
        final GitHubAutomationFailedTriggerPayloadBuilder builder = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .automationIds(List.of("item-0", "item-1", "item-2", "item-3"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenAutomationIdsHasDuplicates() {
        final GitHubAutomationFailedTriggerPayloadBuilder builder = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .automationIds(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyAutomationIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationFailedTriggerPayload value = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .automationIds(source)
                .build();

        source.clear();

        assertThat(value.automationIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenReasonsHasTooFewItems() {
        final GitHubAutomationFailedTriggerPayloadBuilder builder = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .reasons(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveReasonsNull_whenReasonsIsNull() {
        final GitHubAutomationFailedTriggerPayload value = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .reasons(null)
                .build();

        assertThat(value.reasons()).isNull();
    }

    @Test
    void constructor_shouldCopyReasons_whenSourceChanges() {
        final List<GitHubAutomationFailedReasonInput> source =
                new ArrayList<>(List.of(GitHubAutomationFailedReasonInput.REPORTED));
        final GitHubAutomationFailedTriggerPayload value = GitHubAutomationFailedTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationFailedTriggerPayload())
                .reasons(source)
                .build();

        source.clear();

        assertThat(value.reasons()).isEqualTo(List.of(GitHubAutomationFailedReasonInput.REPORTED));
    }
}
