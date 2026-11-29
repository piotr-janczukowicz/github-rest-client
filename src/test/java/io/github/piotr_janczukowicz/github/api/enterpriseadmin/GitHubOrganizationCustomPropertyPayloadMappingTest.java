package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubOrganizationCustomPropertyPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDefaultValue_whenItIsNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .defaultValue(null)
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-default-value-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDefaultValueIsAbsent() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-default-value-absent.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.defaultValue()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDefaultValueIsOfNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .defaultValue(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-default-value-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDefaultValueIsJsonNull() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-default-value-null.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.defaultValue()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-description-absent.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-description-null.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutAllowedValues_whenItIsNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .allowedValues(null)
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-allowed-values-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenAllowedValuesIsAbsent() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-allowed-values-absent.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.allowedValues()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenAllowedValuesIsOfNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .allowedValues(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-allowed-values-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenAllowedValuesIsJsonNull() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-allowed-values-null.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.allowedValues()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutValuesEditableBy_whenItIsNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .valuesEditableBy(null)
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-values-editable-by-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenValuesEditableByIsAbsent() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-values-editable-by-absent.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.valuesEditableBy()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenValuesEditableByIsOfNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .valuesEditableBy(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("organization-custom-property-payload-values-editable-by-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenValuesEditableByIsJsonNull() {
        final GitHubOrganizationCustomPropertyPayload decoded = decode(
                "organization-custom-property-payload-values-editable-by-null.json",
                GitHubOrganizationCustomPropertyPayload.class);

        assertThat(decoded.valuesEditableBy()).isEqualTo(OptionalNull.ofNull());
    }
}
