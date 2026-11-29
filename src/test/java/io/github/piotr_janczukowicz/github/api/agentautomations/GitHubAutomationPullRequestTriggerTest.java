package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestTriggerTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestTriggerBuilder builder = GitHubAutomationPullRequestTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationPullRequestTrigger())
                .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestTriggerBuilder builder = GitHubAutomationPullRequestTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationPullRequestTrigger())
                .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestTriggerBuilder builder = GitHubAutomationPullRequestTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationPullRequestTrigger())
                .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestTriggerBuilder builder = GitHubAutomationPullRequestTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationPullRequestTrigger())
                .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestTriggerBuilder builder = GitHubAutomationPullRequestTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationPullRequestTrigger())
                .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestTrigger value = GitHubAutomationPullRequestTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationPullRequestTrigger())
                .paths(null)
                .build();

        assertThat(value.paths()).isNull();
    }
}
