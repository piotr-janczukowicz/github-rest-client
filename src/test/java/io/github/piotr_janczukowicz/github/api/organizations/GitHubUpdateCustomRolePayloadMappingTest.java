package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateCustomRolePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateCustomRolePayload value = GitHubUpdateCustomRolePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateCustomRolePayload())
                .description(null)
                .build();
        final JsonNode expected = tree("update-custom-role-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateCustomRolePayload decoded =
                decode("update-custom-role-payload-description-absent.json", GitHubUpdateCustomRolePayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateCustomRolePayload value = GitHubUpdateCustomRolePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateCustomRolePayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-custom-role-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateCustomRolePayload decoded =
                decode("update-custom-role-payload-description-null.json", GitHubUpdateCustomRolePayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
