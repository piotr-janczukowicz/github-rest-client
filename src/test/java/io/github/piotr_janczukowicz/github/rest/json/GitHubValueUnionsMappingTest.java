package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentPayloadValue;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentPayloadValueUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueLabelBuilder;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubCopilotContentExclusionRule;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubCopilotContentExclusionRuleIfAnyMatch;
import io.github.piotr_janczukowicz.github.api.copilot.GitHubCopilotContentExclusionRuleIfNoneMatch;
import io.github.piotr_janczukowicz.github.api.scim.GitHubScimOperationValue;
import io.github.piotr_janczukowicz.github.api.scim.GitHubScimOperationValueUnknown;
import io.github.piotr_janczukowicz.github.api.scim.GitHubUpdateAttributeForUserValue;
import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.BaseMappingTest;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class GitHubValueUnionsMappingTest extends BaseMappingTest {

    private <T> T read(final String json, final Class<T> type) {
        return codec().decode(json.getBytes(StandardCharsets.UTF_8), type);
    }

    @Test
    void decode_shouldKeepEveryItem_whenAScimValueIsAListOfAnything() {
        final String json = "[\"a\", 1, {\"k\": true}]";

        final GitHubScimOperationValue decoded = read(json, GitHubScimOperationValue.class);

        assertThat(decoded).isEqualTo(GitHubScimOperationValue.of(List.of("a", 1, Map.of("k", true))));
    }

    @Test
    void decode_shouldKeepANullItem_whenAScimValueIsAList() {
        final String json = "[{\"k\": 1}, null]";

        final GitHubScimOperationValue decoded = read(json, GitHubScimOperationValue.class);

        assertThat(decoded).isEqualTo(GitHubScimOperationValue.of(Arrays.asList(Map.of("k", 1), null)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "true", "1.5"})
    void decode_shouldKeepTheToken_whenAScimValueIsANumberOrABoolean(final String json) {
        final GitHubScimOperationValue decoded = read(json, GitHubScimOperationValue.class);

        assertThat(decoded).isInstanceOf(GitHubScimOperationValueUnknown.class);
    }

    @Test
    void decode_shouldReadAMap_whenAScimValueIsAnObject() {
        final String json = "{\"active\": false}";

        final GitHubScimOperationValue decoded = read(json, GitHubScimOperationValue.class);

        assertThat(decoded).isEqualTo(GitHubScimOperationValue.of(Map.of("active", false)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "true", "[\"a\"]", "[null]"})
    void decode_shouldRefuseTheToken_whenARequestOnlyUnionTakesNoSuchBranch(final String json) {
        final Throwable thrown = catchThrowable(() -> read(json, GitHubUpdateAttributeForUserValue.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }

    @Test
    void decode_shouldTakeTheFirstProperty_whenARuleHasBothMatchKeys() {
        final String anyFirst = "{\"ifAnyMatch\": [\"*.rs\"], \"ifNoneMatch\": [\"*.md\"]}";
        final String noneFirst = "{\"ifNoneMatch\": [\"*.md\"], \"ifAnyMatch\": [\"*.rs\"]}";

        final GitHubCopilotContentExclusionRule any = read(anyFirst, GitHubCopilotContentExclusionRule.class);
        final GitHubCopilotContentExclusionRule none = read(noneFirst, GitHubCopilotContentExclusionRule.class);

        assertSoftly(softly -> {
            softly.assertThat(any).isInstanceOf(GitHubCopilotContentExclusionRuleIfAnyMatch.class);
            softly.assertThat(none).isInstanceOf(GitHubCopilotContentExclusionRuleIfNoneMatch.class);
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"{}", "{\"other\": [\"a\"]}", "[]", "1", "true"})
    void decode_shouldRefuseTheValue_whenARuleMatchesNoBranch(final String json) {
        final Throwable thrown = catchThrowable(() -> read(json, GitHubCopilotContentExclusionRule.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }

    @Test
    void decode_shouldKeepTheNulls_whenAPayloadIsAnObject() {
        final String json = "{\"a\": null, \"b\": 1}";

        final GitHubDeploymentPayloadValue decoded = read(json, GitHubDeploymentPayloadValue.class);

        assertThat(decoded)
                .isInstanceOfSatisfying(
                        GitHubDeploymentPayloadValue.Fields.class,
                        fields -> assertThat(fields.fields()).containsEntry("a", null));
    }

    @Test
    void decode_shouldKeepTheToken_whenAPayloadIsANumber() {
        final GitHubDeploymentPayloadValue decoded = read("2", GitHubDeploymentPayloadValue.class);

        assertThat(decoded).isEqualTo(new GitHubDeploymentPayloadValueUnknown(2));
    }

    @Test
    void decode_shouldSetOnlyTheName_whenAnIssueLabelIsAString() {
        final GitHubIssueLabel decoded = read("\"bug\"", GitHubIssueLabel.class);

        assertThat(decoded)
                .isEqualTo(GitHubIssueLabelBuilder.builder().name("bug").build());
    }

    @Test
    void decode_shouldReadTheProperties_whenAnIssueLabelIsAnObject() {
        final String json = "{\"name\": \"bug\", \"default\": true}";

        final GitHubIssueLabel decoded = read(json, GitHubIssueLabel.class);

        assertThat(decoded)
                .isEqualTo(GitHubIssueLabelBuilder.builder()
                        .name("bug")
                        .isDefault(true)
                        .build());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "true", "[]"})
    void decode_shouldRefuseTheValue_whenAnIssueLabelIsNeitherAStringNorAnObject(final String json) {
        final Throwable thrown = catchThrowable(() -> read(json, GitHubIssueLabel.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }
}
