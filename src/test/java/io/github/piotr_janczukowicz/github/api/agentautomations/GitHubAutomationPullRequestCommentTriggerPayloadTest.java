package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationPullRequestCommentTriggerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCommentTypesIsNull() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .commentTypes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commentTypes");
    }

    @Test
    void constructor_shouldRefuse_whenCommentTypesHasTooFewItems() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .commentTypes(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyCommentTypes_whenSourceChanges() {
        final List<GitHubAutomationPullRequestCommentCommentTypeInput> source =
                new ArrayList<>(List.of(GitHubAutomationPullRequestCommentCommentTypeInput.TIMELINE_COMMENT));
        final GitHubAutomationPullRequestCommentTriggerPayload value =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .commentTypes(source)
                        .build();

        source.clear();

        assertThat(value.commentTypes())
                .isEqualTo(List.of(GitHubAutomationPullRequestCommentCommentTypeInput.TIMELINE_COMMENT));
    }

    @Test
    void constructor_shouldRefuse_whenQueryIsTooShort() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .query("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQueryHasTheMinimumLength() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .query("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasTooFewItems() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .paths(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPathsHasATooShortItem() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .paths(List.of(""));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathsItemsFitTheirLimits() {
        final GitHubAutomationPullRequestCommentTriggerPayloadBuilder builder =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .paths(List.of("item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeavePathsNull_whenPathsIsNull() {
        final GitHubAutomationPullRequestCommentTriggerPayload value =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .paths(null)
                        .build();

        assertThat(value.paths()).isNull();
    }

    @Test
    void constructor_shouldCopyPaths_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationPullRequestCommentTriggerPayload value =
                GitHubAutomationPullRequestCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationPullRequestCommentTriggerPayload())
                        .paths(source)
                        .build();

        source.clear();

        assertThat(value.paths()).isEqualTo(List.of("item-0"));
    }
}
