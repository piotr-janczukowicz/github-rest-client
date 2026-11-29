package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCustomPropertyBatchItemPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDefaultValue_whenItIsNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .defaultValue(null)
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-default-value-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDefaultValueIsAbsent() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-default-value-absent.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.defaultValue()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDefaultValueIsOfNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .defaultValue(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-default-value-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDefaultValueIsJsonNull() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-default-value-null.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.defaultValue()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-description-absent.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-description-null.json", GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutAllowedValues_whenItIsNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .allowedValues(null)
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-allowed-values-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenAllowedValuesIsAbsent() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-allowed-values-absent.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.allowedValues()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenAllowedValuesIsOfNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .allowedValues(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-allowed-values-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenAllowedValuesIsJsonNull() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-allowed-values-null.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.allowedValues()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutValuesEditableBy_whenItIsNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .valuesEditableBy(null)
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-values-editable-by-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenValuesEditableByIsAbsent() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-values-editable-by-absent.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.valuesEditableBy()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenValuesEditableByIsOfNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .valuesEditableBy(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-values-editable-by-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValuesEditableByIsJsonNull() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-values-editable-by-null.json",
                GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.valuesEditableBy()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutRegex_whenItIsNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .regex(null)
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-regex-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRegexIsAbsent() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-regex-absent.json", GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.regex()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRegexIsOfNull() {
        final GitHubCustomPropertyBatchItemPayload value = GitHubCustomPropertyBatchItemPayloadBuilder.builder(
                        CommonCatalogFixtures.customPropertyBatchItemPayload())
                .regex(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("custom-property-batch-item-payload-regex-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRegexIsJsonNull() {
        final GitHubCustomPropertyBatchItemPayload decoded = decode(
                "custom-property-batch-item-payload-regex-null.json", GitHubCustomPropertyBatchItemPayload.class);

        assertThat(decoded.regex()).isEqualTo(OptionalNull.ofNull());
    }
}
