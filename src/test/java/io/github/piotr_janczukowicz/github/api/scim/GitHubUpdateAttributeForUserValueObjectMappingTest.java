package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateAttributeForUserValueObjectMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutActive_whenItIsNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .active(null)
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-active-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenActiveIsAbsent() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-active-absent.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.active()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenActiveIsOfNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .active(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-active-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenActiveIsJsonNull() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-active-null.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.active()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutUserName_whenItIsNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .userName(null)
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-userName-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenUserNameIsAbsent() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-userName-absent.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.userName()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenUserNameIsOfNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .userName(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-userName-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenUserNameIsJsonNull() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-userName-null.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.userName()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutExternalId_whenItIsNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .externalId(null)
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-externalId-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExternalIdIsAbsent() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-externalId-absent.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.externalId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExternalIdIsOfNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .externalId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-externalId-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExternalIdIsJsonNull() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-externalId-null.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.externalId()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutGivenName_whenItIsNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .givenName(null)
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-givenName-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenGivenNameIsAbsent() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-givenName-absent.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.givenName()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenGivenNameIsOfNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .givenName(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-givenName-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenGivenNameIsJsonNull() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-givenName-null.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.givenName()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutFamilyName_whenItIsNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .familyName(null)
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-familyName-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenFamilyNameIsAbsent() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-familyName-absent.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.familyName()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenFamilyNameIsOfNull() {
        final GitHubUpdateAttributeForUserValueObject value = GitHubUpdateAttributeForUserValueObjectBuilder.builder(
                        ScimCatalogFixtures.updateAttributeForUserValueObject())
                .familyName(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-attribute-for-user-value-object-familyName-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenFamilyNameIsJsonNull() {
        final GitHubUpdateAttributeForUserValueObject decoded = decode(
                "update-attribute-for-user-value-object-familyName-null.json",
                GitHubUpdateAttributeForUserValueObject.class);

        assertThat(decoded.familyName()).isEqualTo(OptionalNull.ofNull());
    }
}
