package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateEnterpriseTeamPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateEnterpriseTeamPayload value = GitHubCreateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("create-enterprise-team-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateEnterpriseTeamPayload decoded = decode(
                "create-enterprise-team-payload-description-absent.json", GitHubCreateEnterpriseTeamPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateEnterpriseTeamPayload value = GitHubCreateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-enterprise-team-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateEnterpriseTeamPayload decoded =
                decode("create-enterprise-team-payload-description-null.json", GitHubCreateEnterpriseTeamPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutGroupId_whenItIsNull() {
        final GitHubCreateEnterpriseTeamPayload value = GitHubCreateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload())
                .groupId(null)
                .build();
        final JsonNode expected = tree("create-enterprise-team-payload-group-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenGroupIdIsAbsent() {
        final GitHubCreateEnterpriseTeamPayload decoded =
                decode("create-enterprise-team-payload-group-id-absent.json", GitHubCreateEnterpriseTeamPayload.class);

        assertThat(decoded.groupId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenGroupIdIsOfNull() {
        final GitHubCreateEnterpriseTeamPayload value = GitHubCreateEnterpriseTeamPayloadBuilder.builder(
                        EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload())
                .groupId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-enterprise-team-payload-group-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenGroupIdIsJsonNull() {
        final GitHubCreateEnterpriseTeamPayload decoded =
                decode("create-enterprise-team-payload-group-id-null.json", GitHubCreateEnterpriseTeamPayload.class);

        assertThat(decoded.groupId()).isEqualTo(OptionalNull.ofNull());
    }
}
