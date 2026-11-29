package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestCommentTriggerTest {

    @Test
    void constructor_shouldRefuseNull_whenCommentTypesIsNull() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .commentTypes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commentTypes");
    }

    @Test
    void constructor_shouldRefuse_whenCommentTypesHasTooFewItems() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .commentTypes(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommentTypesHasTooManyItems() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .commentTypes(List.of(
                                GitHubAutomationPullRequestCommentCommentType.TIMELINE_COMMENT,
                                GitHubAutomationPullRequestCommentCommentType.TIMELINE_COMMENT,
                                GitHubAutomationPullRequestCommentCommentType.TIMELINE_COMMENT));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestCommentTriggerBuilder builder =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestCommentTrigger value =
                GitHubAutomationPullRequestCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTrigger())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }
}
