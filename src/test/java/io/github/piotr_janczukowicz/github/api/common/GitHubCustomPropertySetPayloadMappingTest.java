package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCustomPropertySetPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDefaultValue_whenItIsNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .defaultValue(null)
                .build();
        final JsonNode expected = tree("custom-property-set-payload-default-value-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDefaultValueIsAbsent() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-default-value-absent.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.defaultValue()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDefaultValueIsOfNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .defaultValue(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-set-payload-default-value-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDefaultValueIsJsonNull() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-default-value-null.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.defaultValue()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("custom-property-set-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-description-absent.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-set-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-description-null.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutAllowedValues_whenItIsNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .allowedValues(null)
                .build();
        final JsonNode expected = tree("custom-property-set-payload-allowed-values-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenAllowedValuesIsAbsent() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-allowed-values-absent.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.allowedValues()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenAllowedValuesIsOfNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .allowedValues(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-set-payload-allowed-values-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenAllowedValuesIsJsonNull() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-allowed-values-null.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.allowedValues()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutValuesEditableBy_whenItIsNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .valuesEditableBy(null)
                .build();
        final JsonNode expected = tree("custom-property-set-payload-values-editable-by-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenValuesEditableByIsAbsent() {
        final GitHubCustomPropertySetPayload decoded = decode(
                "custom-property-set-payload-values-editable-by-absent.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.valuesEditableBy()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenValuesEditableByIsOfNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .valuesEditableBy(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-set-payload-values-editable-by-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValuesEditableByIsJsonNull() {
        final GitHubCustomPropertySetPayload decoded = decode(
                "custom-property-set-payload-values-editable-by-null.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.valuesEditableBy()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutRegex_whenItIsNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .regex(null)
                .build();
        final JsonNode expected = tree("custom-property-set-payload-regex-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRegexIsAbsent() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-regex-absent.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.regex()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRegexIsOfNull() {
        final GitHubCustomPropertySetPayload value = GitHubCustomPropertySetPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertySetPayload())
                .regex(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-set-payload-regex-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRegexIsJsonNull() {
        final GitHubCustomPropertySetPayload decoded =
                decode("custom-property-set-payload-regex-null.json", GitHubCustomPropertySetPayload.class);

        assertThat(decoded.regex()).isEqualTo(OptionalNull.ofNull());
    }
}
