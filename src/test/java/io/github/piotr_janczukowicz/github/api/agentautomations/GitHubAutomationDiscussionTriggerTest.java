package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutomationDiscussionTriggerTest {

    @Test
    void constructor_shouldRefuse_whenCategoriesHasTooFewItems() {
        final GitHubAutomationDiscussionTriggerBuilder builder = GitHubAutomationDiscussionTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionTrigger())
                .categories(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCategoriesHasDuplicates() {
        final GitHubAutomationDiscussionTriggerBuilder builder = GitHubAutomationDiscussionTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionTrigger())
                .categories(List.of("item-0", "item-0"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCategoriesNull_whenCategoriesIsNull() {
        final GitHubAutomationDiscussionTrigger value = GitHubAutomationDiscussionTriggerBuilder.builder(
                        AgentAutomationsCatalogFixtures.automationDiscussionTrigger())
                .categories(null)
                .build();

        assertThat(value.categories()).isNull();
    }
}
