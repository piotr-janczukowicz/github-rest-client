package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateTeamPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutParentTeamId_whenItIsNull() {
        final GitHubUpdateTeamPayload value = GitHubUpdateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamPayload())
                .parentTeamId(null)
                .build();
        final JsonNode expected = tree("update-team-payload-parent-team-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenParentTeamIdIsAbsent() {
        final GitHubUpdateTeamPayload decoded =
                decode("update-team-payload-parent-team-id-absent.json", GitHubUpdateTeamPayload.class);

        assertThat(decoded.parentTeamId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenParentTeamIdIsOfNull() {
        final GitHubUpdateTeamPayload value = GitHubUpdateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamPayload())
                .parentTeamId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-team-payload-parent-team-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenParentTeamIdIsJsonNull() {
        final GitHubUpdateTeamPayload decoded =
                decode("update-team-payload-parent-team-id-null.json", GitHubUpdateTeamPayload.class);

        assertThat(decoded.parentTeamId()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutParentTeamSlug_whenItIsNull() {
        final GitHubUpdateTeamPayload value = GitHubUpdateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamPayload())
                .parentTeamSlug(null)
                .build();
        final JsonNode expected = tree("update-team-payload-parent-team-slug-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenParentTeamSlugIsAbsent() {
        final GitHubUpdateTeamPayload decoded =
                decode("update-team-payload-parent-team-slug-absent.json", GitHubUpdateTeamPayload.class);

        assertThat(decoded.parentTeamSlug()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenParentTeamSlugIsOfNull() {
        final GitHubUpdateTeamPayload value = GitHubUpdateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.updateTeamPayload())
                .parentTeamSlug(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-team-payload-parent-team-slug-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenParentTeamSlugIsJsonNull() {
        final GitHubUpdateTeamPayload decoded =
                decode("update-team-payload-parent-team-slug-null.json", GitHubUpdateTeamPayload.class);

        assertThat(decoded.parentTeamSlug()).isEqualTo(OptionalNull.ofNull());
    }
}
