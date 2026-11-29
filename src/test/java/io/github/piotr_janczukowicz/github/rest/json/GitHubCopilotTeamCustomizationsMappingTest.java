package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.copilot.GitHubGetCopilotTeamCustomizationsPluginAssignment;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubGetCopilotTeamCustomizationsPluginAssignmentState;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubGetCopilotTeamCustomizationsResponse;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubSetCopilotTeamCustomizationsPayload;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubSetCopilotTeamCustomizationsPluginAssignment;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubSetCopilotTeamCustomizationsPluginAssignmentState;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubSetCopilotTeamCustomizationsResponse;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubSetCopilotTeamCustomizationsResponsePluginAssignment;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState;
import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GitHubCopilotTeamCustomizationsMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldMapNamedAndAdditional_whenGetResponseHasExtraKey() {
        final GitHubGetCopilotTeamCustomizationsResponse decoded =
                decode("copilot-team-customizations-full.json", GitHubGetCopilotTeamCustomizationsResponse.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.pluginAssignments())
                    .containsExactly(Map.entry(
                            "code-review@acme",
                            new GitHubGetCopilotTeamCustomizationsPluginAssignment(
                                    GitHubGetCopilotTeamCustomizationsPluginAssignmentState.DEFAULT_ENABLED)));
            softly.assertThat(decoded.extraKnownMarketplaces())
                    .containsExactly(Map.entry("acme", Map.of("source", "github")));
            softly.assertThat(decoded.additionalProperties()).containsExactly(Map.entry("futureSetting", "enabled"));
        });
    }

    @Test
    void decode_shouldMapNamedAndAdditional_whenPayloadHasExtraKey() {
        final GitHubSetCopilotTeamCustomizationsPayload decoded =
                decode("copilot-team-customizations-full.json", GitHubSetCopilotTeamCustomizationsPayload.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.pluginAssignments())
                    .containsExactly(Map.entry(
                            "code-review@acme",
                            new GitHubSetCopilotTeamCustomizationsPluginAssignment(
                                    GitHubSetCopilotTeamCustomizationsPluginAssignmentState.DEFAULT_ENABLED)));
            softly.assertThat(decoded.additionalProperties()).containsExactly(Map.entry("futureSetting", "enabled"));
        });
    }

    @Test
    void decode_shouldKeepNullValues_whenResponseHasNullAdditionalAndMarketplaceValue() {
        final GitHubGetCopilotTeamCustomizationsResponse decoded = decode(
                "copilot-team-customizations-null-marketplace-and-additional.json",
                GitHubGetCopilotTeamCustomizationsResponse.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.extraKnownMarketplaces()).containsEntry("acme", null);
            softly.assertThat(decoded.additionalProperties()).containsEntry("futureSetting", null);
        });
    }

    @Test
    void decode_shouldKeepANullAdditionalValueButRefuseANullMarketplaceValue_whenPayloadHasBoth() {
        final Throwable thrown = catchThrowable(() -> decode(
                "copilot-team-customizations-null-marketplace-and-additional.json",
                GitHubSetCopilotTeamCustomizationsPayload.class));
        final GitHubSetCopilotTeamCustomizationsPayload additionalOnly = decode(
                "copilot-team-customizations-null-additional.json", GitHubSetCopilotTeamCustomizationsPayload.class);

        assertSoftly(softly -> {
            softly.assertThat(thrown).isInstanceOf(JsonDecodeException.class); // a request record copies its typed maps
            softly.assertThat(additionalOnly.additionalProperties()).containsEntry("futureSetting", null);
        });
    }

    @Test
    void decode_shouldMapNamedAndAdditional_whenSetResponseHasExtraKey() {
        final GitHubSetCopilotTeamCustomizationsResponse decoded =
                decode("copilot-team-customizations-full.json", GitHubSetCopilotTeamCustomizationsResponse.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.pluginAssignments())
                    .containsExactly(Map.entry(
                            "code-review@acme",
                            new GitHubSetCopilotTeamCustomizationsResponsePluginAssignment(
                                    GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState.DEFAULT_ENABLED)));
            softly.assertThat(decoded.additionalProperties()).containsExactly(Map.entry("futureSetting", "enabled"));
        });
    }

    @Test
    void decode_shouldReturnEmptyComponents_whenObjectEmpty() {
        final GitHubGetCopilotTeamCustomizationsResponse decoded =
                decode("copilot-team-customizations-empty.json", GitHubGetCopilotTeamCustomizationsResponse.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.pluginAssignments()).isNull();
            softly.assertThat(decoded.extraKnownMarketplaces()).isNull();
            softly.assertThat(decoded.additionalProperties()).isEmpty();
        });
    }

    @Test
    void decode_shouldTreatExplicitNullNamedFieldAsAbsent_whenJsonHasNull() {
        final GitHubGetCopilotTeamCustomizationsResponse decoded = decode(
                "copilot-team-customizations-null-named-fields.json", GitHubGetCopilotTeamCustomizationsResponse.class);

        assertSoftly(softly -> {
            softly.assertThat(decoded.pluginAssignments()).isNull();
            softly.assertThat(decoded.extraKnownMarketplaces()).isNull();
            softly.assertThat(decoded.additionalProperties()).isEmpty();
        });
    }

    @Test
    void decode_shouldThrow_whenPluginAssignmentsNotAnObject() {
        final Throwable thrown = catchThrowable(() -> decode(
                "copilot-team-customizations-plugin-assignments-number.json",
                GitHubGetCopilotTeamCustomizationsResponse.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }

    @Test
    void encodeDecode_shouldRoundTrip_whenNamedAndAdditionalSet() {
        final GitHubGetCopilotTeamCustomizationsResponse decoded =
                decode("copilot-team-customizations-full.json", GitHubGetCopilotTeamCustomizationsResponse.class);

        final GitHubGetCopilotTeamCustomizationsResponse roundTripped =
                roundTrip(decoded, GitHubGetCopilotTeamCustomizationsResponse.class);

        assertThat(roundTripped).isEqualTo(decoded);
    }
}
