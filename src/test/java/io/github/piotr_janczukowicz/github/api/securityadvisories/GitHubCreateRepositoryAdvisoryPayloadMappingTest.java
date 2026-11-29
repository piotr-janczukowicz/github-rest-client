package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateRepositoryAdvisoryPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCveId_whenItIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cveId(null)
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-cve-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCveIdIsAbsent() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-cve-id-absent.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cveId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCveIdIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cveId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-cve-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCveIdIsJsonNull() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-cve-id-null.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cveId()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCweIds_whenItIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cweIds(null)
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-cwe-ids-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCweIdsIsAbsent() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-cwe-ids-absent.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cweIds()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCweIdsIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cweIds(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-cwe-ids-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCweIdsIsJsonNull() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-cwe-ids-null.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cweIds()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCredits_whenItIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .credits(null)
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-credits-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCreditsIsAbsent() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-credits-absent.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.credits()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCreditsIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .credits(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-credits-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCreditsIsJsonNull() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-credits-null.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.credits()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutSeverity_whenItIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .severity(null)
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-severity-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenSeverityIsAbsent() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-severity-absent.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.severity()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenSeverityIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .severity(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-severity-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenSeverityIsJsonNull() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-severity-null.json", GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.severity()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCvssVectorString_whenItIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cvssVectorString(null)
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-cvss-vector-string-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCvssVectorStringIsAbsent() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-cvss-vector-string-absent.json",
                GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cvssVectorString()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCvssVectorStringIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cvssVectorString(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-repository-advisory-payload-cvss-vector-string-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCvssVectorStringIsJsonNull() {
        final GitHubCreateRepositoryAdvisoryPayload decoded = decode(
                "create-repository-advisory-payload-cvss-vector-string-null.json",
                GitHubCreateRepositoryAdvisoryPayload.class);

        assertThat(decoded.cvssVectorString()).isEqualTo(OptionalNull.ofNull());
    }
}
