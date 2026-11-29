package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuse_whenMinLengthIsBelowTheMinimum() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems())
                        .minLength(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinLengthIsTheMinimum() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayItemsBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArrayItems())
                        .minLength(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
