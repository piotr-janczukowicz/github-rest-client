package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateCustomRepoRolePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateCustomRepoRolePayload value = GitHubCreateCustomRepoRolePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createCustomRepoRolePayload())
                .description(null)
                .build();
        final JsonNode expected = tree("create-custom-repo-role-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateCustomRepoRolePayload decoded = decode(
                "create-custom-repo-role-payload-description-absent.json", GitHubCreateCustomRepoRolePayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateCustomRepoRolePayload value = GitHubCreateCustomRepoRolePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createCustomRepoRolePayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-custom-repo-role-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateCustomRepoRolePayload decoded = decode(
                "create-custom-repo-role-payload-description-null.json", GitHubCreateCustomRepoRolePayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
