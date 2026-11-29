package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateRepositoryAdvisoryPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCveId_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cveId(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-cve-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCveIdIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-cve-id-absent.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cveId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCveIdIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cveId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-cve-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCveIdIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-cve-id-null.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cveId()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCweIds_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cweIds(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-cwe-ids-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCweIdsIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-cwe-ids-absent.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cweIds()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCweIdsIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cweIds(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-cwe-ids-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCweIdsIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-cwe-ids-null.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cweIds()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCredits_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .credits(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-credits-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCreditsIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-credits-absent.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.credits()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCreditsIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .credits(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-credits-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCreditsIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-credits-null.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.credits()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutSeverity_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .severity(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-severity-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenSeverityIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-severity-absent.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.severity()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenSeverityIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .severity(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-severity-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenSeverityIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-severity-null.json", GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.severity()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCvssVectorString_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cvssVectorString(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-cvss-vector-string-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCvssVectorStringIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-cvss-vector-string-absent.json",
                GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cvssVectorString()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCvssVectorStringIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cvssVectorString(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-cvss-vector-string-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCvssVectorStringIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-cvss-vector-string-null.json",
                GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cvssVectorString()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCollaboratingUsers_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingUsers(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-collaborating-users-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCollaboratingUsersIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-collaborating-users-absent.json",
                GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.collaboratingUsers()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCollaboratingUsersIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingUsers(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-collaborating-users-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCollaboratingUsersIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-collaborating-users-null.json",
                GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.collaboratingUsers()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCollaboratingTeams_whenItIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingTeams(null)
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-collaborating-teams-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCollaboratingTeamsIsAbsent() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-collaborating-teams-absent.json",
                GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.collaboratingTeams()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCollaboratingTeamsIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingTeams(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-advisory-payload-collaborating-teams-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCollaboratingTeamsIsJsonNull() {
        final GitHubUpdateRepositoryAdvisoryPayload decoded = decode(
                "update-repository-advisory-payload-collaborating-teams-null.json",
                GitHubUpdateRepositoryAdvisoryPayload.class);

        assertThat(decoded.collaboratingTeams()).isEqualTo(OptionalNull.ofNull());
    }
}
