package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateEnterpriseTeamPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutName_whenItIsNull() {
        final GitHubUpdateEnterpriseTeamPayload value = GitHubUpdateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload())
                .name(null)
                .build();
        final JsonNode expected = tree("update-enterprise-team-payload-name-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenNameIsAbsent() {
        final GitHubUpdateEnterpriseTeamPayload decoded =
                decode("update-enterprise-team-payload-name-absent.json", GitHubUpdateEnterpriseTeamPayload.class);

        assertThat(decoded.name()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenNameIsOfNull() {
        final GitHubUpdateEnterpriseTeamPayload value = GitHubUpdateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload())
                .name(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-enterprise-team-payload-name-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenNameIsJsonNull() {
        final GitHubUpdateEnterpriseTeamPayload decoded =
                decode("update-enterprise-team-payload-name-null.json", GitHubUpdateEnterpriseTeamPayload.class);

        assertThat(decoded.name()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubUpdateEnterpriseTeamPayload value = GitHubUpdateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("update-enterprise-team-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubUpdateEnterpriseTeamPayload decoded = decode(
                "update-enterprise-team-payload-description-absent.json", GitHubUpdateEnterpriseTeamPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubUpdateEnterpriseTeamPayload value = GitHubUpdateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-enterprise-team-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubUpdateEnterpriseTeamPayload decoded =
                decode("update-enterprise-team-payload-description-null.json", GitHubUpdateEnterpriseTeamPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutGroupId_whenItIsNull() {
        final GitHubUpdateEnterpriseTeamPayload value = GitHubUpdateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload())
                .groupId(null)
                .build();
        final JsonNode expected = tree("update-enterprise-team-payload-group-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenGroupIdIsAbsent() {
        final GitHubUpdateEnterpriseTeamPayload decoded =
                decode("update-enterprise-team-payload-group-id-absent.json", GitHubUpdateEnterpriseTeamPayload.class);

        assertThat(decoded.groupId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenGroupIdIsOfNull() {
        final GitHubUpdateEnterpriseTeamPayload value = GitHubUpdateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload())
                .groupId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-enterprise-team-payload-group-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenGroupIdIsJsonNull() {
        final GitHubUpdateEnterpriseTeamPayload decoded =
                decode("update-enterprise-team-payload-group-id-null.json", GitHubUpdateEnterpriseTeamPayload.class);

        assertThat(decoded.groupId()).isEqualTo(OptionalNull.ofNull());
    }
}
