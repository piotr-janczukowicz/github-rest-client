package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationIssueTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationIssueTriggerPayloadBuilder builder = GitHubAutomationIssueTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueTriggerPayload())
                .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationIssueTriggerPayloadBuilder builder = GitHubAutomationIssueTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationIssueTriggerPayload())
                .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
