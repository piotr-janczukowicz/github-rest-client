package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetCopilotTeamCustomizationsPayloadTest {

    @Test
    void constructor_shouldCopyPluginAssignments_whenSourceChanges() {
        final Map<String, GitHubSetCopilotTeamCustomizationsPluginAssignment> source =
                new HashMap<>(Map.of("key", CopilotCatalogFixtures.setCopilotTeamCustomizationsPluginAssignment()));
        final GitHubSetCopilotTeamCustomizationsPayload value =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .pluginAssignments(source)
                        .build();

        source.clear();

        assertThat(value.pluginAssignments())
                .isEqualTo(Map.of("key", CopilotCatalogFixtures.setCopilotTeamCustomizationsPluginAssignment()));
    }

    @Test
    void constructor_shouldLeaveExtraKnownMarketplacesNull_whenExtraKnownMarketplacesIsNull() {
        final GitHubSetCopilotTeamCustomizationsPayload value =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .extraKnownMarketplaces(null)
                        .build();

        assertThat(value.extraKnownMarketplaces()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenExtraKnownMarketplacesHasANullItem() {
        final GitHubSetCopilotTeamCustomizationsPayloadBuilder builder =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .extraKnownMarketplaces(Collections.singletonMap("key", null));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("extraKnownMarketplaces");
    }

    @Test
    void constructor_shouldCopyExtraKnownMarketplaces_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Map<String, Object>> source = new HashMap<>(Map.of("key", nested));
        final GitHubSetCopilotTeamCustomizationsPayload value =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .extraKnownMarketplaces(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.extraKnownMarketplaces()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubSetCopilotTeamCustomizationsPayload value =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubSetCopilotTeamCustomizationsPayload value =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final GitHubSetCopilotTeamCustomizationsPayload value =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsPluginAssignments() {
        final GitHubSetCopilotTeamCustomizationsPayloadBuilder builder =
                GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(
                                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload())
                        .additionalProperties(Map.of("pluginAssignments", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("pluginAssignments");
    }
}
