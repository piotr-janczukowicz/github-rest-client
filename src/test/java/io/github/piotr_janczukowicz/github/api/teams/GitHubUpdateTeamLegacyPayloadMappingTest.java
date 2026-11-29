package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateTeamLegacyPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutParentTeamId_whenItIsNull() {
        final GitHubUpdateTeamLegacyPayload value = GitHubUpdateTeamLegacyPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamLegacyPayload())
                .parentTeamId(null)
                .build();
        final JsonNode expected = tree("update-team-legacy-payload-parent-team-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenParentTeamIdIsAbsent() {
        final GitHubUpdateTeamLegacyPayload decoded =
                decode("update-team-legacy-payload-parent-team-id-absent.json", GitHubUpdateTeamLegacyPayload.class);

        assertThat(decoded.parentTeamId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenParentTeamIdIsOfNull() {
        final GitHubUpdateTeamLegacyPayload value = GitHubUpdateTeamLegacyPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamLegacyPayload())
                .parentTeamId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-team-legacy-payload-parent-team-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenParentTeamIdIsJsonNull() {
        final GitHubUpdateTeamLegacyPayload decoded =
                decode("update-team-legacy-payload-parent-team-id-null.json", GitHubUpdateTeamLegacyPayload.class);

        assertThat(decoded.parentTeamId()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutParentTeamSlug_whenItIsNull() {
        final GitHubUpdateTeamLegacyPayload value = GitHubUpdateTeamLegacyPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamLegacyPayload())
                .parentTeamSlug(null)
                .build();
        final JsonNode expected = tree("update-team-legacy-payload-parent-team-slug-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenParentTeamSlugIsAbsent() {
        final GitHubUpdateTeamLegacyPayload decoded =
                decode("update-team-legacy-payload-parent-team-slug-absent.json", GitHubUpdateTeamLegacyPayload.class);

        assertThat(decoded.parentTeamSlug()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenParentTeamSlugIsOfNull() {
        final GitHubUpdateTeamLegacyPayload value = GitHubUpdateTeamLegacyPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamLegacyPayload())
                .parentTeamSlug(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-team-legacy-payload-parent-team-slug-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenParentTeamSlugIsJsonNull() {
        final GitHubUpdateTeamLegacyPayload decoded =
                decode("update-team-legacy-payload-parent-team-slug-null.json", GitHubUpdateTeamLegacyPayload.class);

        assertThat(decoded.parentTeamSlug()).isEqualTo(OptionalNull.ofNull());
    }
}
