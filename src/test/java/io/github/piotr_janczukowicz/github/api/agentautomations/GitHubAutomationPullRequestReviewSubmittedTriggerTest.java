package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestReviewSubmittedTriggerTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestReviewSubmittedTrigger value =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenStatesIsNull() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .states(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("states");
    }

    @Test
    void constructor_shouldRefuse_whenStatesHasTooFewItems() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .states(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenStatesHasTooManyItems() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTrigger())
                        .states(List.of(
                                GitHubAutomationPullRequestReviewSubmittedState.APPROVED,
                                GitHubAutomationPullRequestReviewSubmittedState.APPROVED,
                                GitHubAutomationPullRequestReviewSubmittedState.APPROVED,
                                GitHubAutomationPullRequestReviewSubmittedState.APPROVED));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }
}
