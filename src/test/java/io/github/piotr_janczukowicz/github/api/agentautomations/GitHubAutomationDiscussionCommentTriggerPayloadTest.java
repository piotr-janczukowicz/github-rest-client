package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationDiscussionCommentTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenCommentTypesHasTooFewItems() {
        final GitHubAutomationDiscussionCommentTriggerPayloadBuilder builder =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .commentTypes(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCommentTypesNull_whenCommentTypesIsNull() {
        final GitHubAutomationDiscussionCommentTriggerPayload value =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .commentTypes(null)
                        .build();

        assertThat(value.commentTypes()).isNull();
    }

    @Test
    void constructor_shouldCopyCommentTypes_whenSourceChanges() {
        final List<GitHubAutomationDiscussionCommentCommentTypeInput> source =
                new ArrayList<>(List.of(GitHubAutomationDiscussionCommentCommentTypeInput.COMMENT));
        final GitHubAutomationDiscussionCommentTriggerPayload value =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .commentTypes(source)
                        .build();

        source.clear();

        assertThat(value.commentTypes()).isEqualTo(List.of(GitHubAutomationDiscussionCommentCommentTypeInput.COMMENT));
    }

    @Test
    void constructor_shouldRefuse_whenCategoriesHasTooFewItems() {
        final GitHubAutomationDiscussionCommentTriggerPayloadBuilder builder =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .categories(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCategoriesHasDuplicates() {
        final GitHubAutomationDiscussionCommentTriggerPayloadBuilder builder =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .categories(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCategoriesNull_whenCategoriesIsNull() {
        final GitHubAutomationDiscussionCommentTriggerPayload value =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .categories(null)
                        .build();

        assertThat(value.categories()).isNull();
    }

    @Test
    void constructor_shouldCopyCategories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationDiscussionCommentTriggerPayload value =
                GitHubAutomationDiscussionCommentTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTriggerPayload())
                        .categories(source)
                        .build();

        source.clear();

        assertThat(value.categories()).isEqualTo(List.of("item-0"));
    }
}
