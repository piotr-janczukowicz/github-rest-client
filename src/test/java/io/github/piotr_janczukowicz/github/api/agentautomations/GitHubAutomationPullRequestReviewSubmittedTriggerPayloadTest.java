package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestReviewSubmittedTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayload value =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldCopyPaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayload value =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .paths(source)
                        .build();

        source.clear();

        assertThat(value.paths()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenStatesIsNull() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .states(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("states");
    }

    @Test
    void constructor_shouldRefuse_whenStatesHasTooFewItems() {
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .states(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyStates_whenSourceChanges() {
        final List<GitHubAutomationPullRequestReviewSubmittedStateInput> source =
                new ArrayList<>(List.of(GitHubAutomationPullRequestReviewSubmittedStateInput.APPROVED));
        final GitHubAutomationPullRequestReviewSubmittedTriggerPayload value =
                GitHubAutomationPullRequestReviewSubmittedTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestReviewSubmittedTriggerPayload())
                        .states(source)
                        .build();

        source.clear();

        assertThat(value.states()).isEqualTo(List.of(GitHubAutomationPullRequestReviewSubmittedStateInput.APPROVED));
    }
}
