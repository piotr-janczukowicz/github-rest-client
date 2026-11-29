package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArray())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenItemsIsNull() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArray())
                        .items(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void constructor_shouldRefuse_whenMinItemsIsBelowTheMinimum() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArray())
                        .minItems(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMinItemsIsTheMinimum() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArray())
                        .minItems(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxItemsIsBelowTheMinimum() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArray())
                        .maxItems(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxItemsIsTheMinimum() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder builder =
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayBuilder.builder(
                                AgentAutomationsCatalogFixtures
                                        .listAvailableRepoAutomationTriggersItemFieldSchemaArray())
                        .maxItems(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
