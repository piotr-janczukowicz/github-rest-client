package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationDiscussionCommentTriggerTest {

    @Test
    void constructor_shouldRefuse_whenCommentTypesHasTooFewItems() {
        final GitHubAutomationDiscussionCommentTriggerBuilder builder =
                GitHubAutomationDiscussionCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger())
                        .commentTypes(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommentTypesHasTooManyItems() {
        final GitHubAutomationDiscussionCommentTriggerBuilder builder =
                GitHubAutomationDiscussionCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger())
                        .commentTypes(List.of(
                                GitHubAutomationDiscussionCommentCommentType.COMMENT,
                                GitHubAutomationDiscussionCommentCommentType.COMMENT,
                                GitHubAutomationDiscussionCommentCommentType.COMMENT));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCommentTypesNull_whenCommentTypesIsNull() {
        final GitHubAutomationDiscussionCommentTrigger value = GitHubAutomationDiscussionCommentTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger())
                .commentTypes(null)
                .build();

        assertThat(value.commentTypes()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCategoriesHasTooFewItems() {
        final GitHubAutomationDiscussionCommentTriggerBuilder builder =
                GitHubAutomationDiscussionCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger())
                        .categories(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCategoriesHasDuplicates() {
        final GitHubAutomationDiscussionCommentTriggerBuilder builder =
                GitHubAutomationDiscussionCommentTriggerBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger())
                        .categories(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCategoriesNull_whenCategoriesIsNull() {
        final GitHubAutomationDiscussionCommentTrigger value = GitHubAutomationDiscussionCommentTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionCommentTrigger())
                .categories(null)
                .build();

        assertThat(value.categories()).isNull();
    }
}
