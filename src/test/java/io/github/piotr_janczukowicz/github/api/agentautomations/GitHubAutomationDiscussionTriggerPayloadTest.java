package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationDiscussionTriggerPayloadTest {

    @Test
    void constructor_shouldRefuse_whenCategoriesHasTooFewItems() {
        final GitHubAutomationDiscussionTriggerPayloadBuilder builder =
                GitHubAutomationDiscussionTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionTriggerPayload())
                        .categories(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCategoriesHasDuplicates() {
        final GitHubAutomationDiscussionTriggerPayloadBuilder builder =
                GitHubAutomationDiscussionTriggerPayloadBuilder.builder(
                                AgentAutomationsCatalogFixtures.automationDiscussionTriggerPayload())
                        .categories(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCategoriesNull_whenCategoriesIsNull() {
        final GitHubAutomationDiscussionTriggerPayload value = GitHubAutomationDiscussionTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionTriggerPayload())
                .categories(null)
                .build();

        assertThat(value.categories()).isNull();
    }

    @Test
    void constructor_shouldCopyCategories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAutomationDiscussionTriggerPayload value = GitHubAutomationDiscussionTriggerPayloadBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionTriggerPayload())
                .categories(source)
                .build();

        source.clear();

        assertThat(value.categories()).isEqualTo(List.of("item-0"));
    }
}
