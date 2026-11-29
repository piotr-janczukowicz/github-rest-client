package io.github.piotr_janczukowicz.github.api.privateregistries;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateOrgPrivateRegistryPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutUsername_whenItIsNull() {
        final GitHubUpdateOrgPrivateRegistryPayload value = GitHubUpdateOrgPrivateRegistryPayloadBuilder.builder(
                        PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload())
                .username(null)
                .build();
        final JsonNode expected = tree("update-org-private-registry-payload-username-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenUsernameIsAbsent() {
        final GitHubUpdateOrgPrivateRegistryPayload decoded = decode(
                "update-org-private-registry-payload-username-absent.json",
                GitHubUpdateOrgPrivateRegistryPayload.class);

        assertThat(decoded.username()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenUsernameIsOfNull() {
        final GitHubUpdateOrgPrivateRegistryPayload value = GitHubUpdateOrgPrivateRegistryPayloadBuilder.builder(
                        PrivateRegistriesCatalogFixtures.updateOrgPrivateRegistryPayload())
                .username(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-org-private-registry-payload-username-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenUsernameIsJsonNull() {
        final GitHubUpdateOrgPrivateRegistryPayload decoded = decode(
                "update-org-private-registry-payload-username-null.json", GitHubUpdateOrgPrivateRegistryPayload.class);

        assertThat(decoded.username()).isEqualTo(OptionalNull.ofNull());
    }
}
