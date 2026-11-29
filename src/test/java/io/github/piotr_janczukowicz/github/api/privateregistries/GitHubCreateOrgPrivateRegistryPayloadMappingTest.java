package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateOrgPrivateRegistryPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutUsername_whenItIsNull() {
        final GitHubCreateOrgPrivateRegistryPayload value = GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(
                        PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload())
                .username(null)
                .build();
        final JsonNode expected = tree("create-org-private-registry-payload-username-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenUsernameIsAbsent() {
        final GitHubCreateOrgPrivateRegistryPayload decoded = decode(
                "create-org-private-registry-payload-username-absent.json",
                GitHubCreateOrgPrivateRegistryPayload.class);

        assertThat(decoded.username()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenUsernameIsOfNull() {
        final GitHubCreateOrgPrivateRegistryPayload value = GitHubCreateOrgPrivateRegistryPayloadBuilder.builder(
                        PrivateRegistriesCatalogFixtures.createOrgPrivateRegistryPayload())
                .username(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-org-private-registry-payload-username-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenUsernameIsJsonNull() {
        final GitHubCreateOrgPrivateRegistryPayload decoded = decode(
                "create-org-private-registry-payload-username-null.json", GitHubCreateOrgPrivateRegistryPayload.class);

        assertThat(decoded.username()).isEqualTo(OptionalNull.ofNull());
    }
}
