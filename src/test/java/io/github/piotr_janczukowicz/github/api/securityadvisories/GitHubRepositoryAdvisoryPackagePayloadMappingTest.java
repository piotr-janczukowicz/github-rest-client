package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubRepositoryAdvisoryPackagePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutName_whenItIsNull() {
        final GitHubRepositoryAdvisoryPackagePayload value = GitHubRepositoryAdvisoryPackagePayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryPackagePayload())
                .name(null)
                .build();
        final JsonNode expected = tree("repository-advisory-package-payload-name-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenNameIsAbsent() {
        final GitHubRepositoryAdvisoryPackagePayload decoded = decode(
                "repository-advisory-package-payload-name-absent.json", GitHubRepositoryAdvisoryPackagePayload.class);

        assertThat(decoded.name()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenNameIsOfNull() {
        final GitHubRepositoryAdvisoryPackagePayload value = GitHubRepositoryAdvisoryPackagePayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryPackagePayload())
                .name(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("repository-advisory-package-payload-name-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenNameIsJsonNull() {
        final GitHubRepositoryAdvisoryPackagePayload decoded = decode(
                "repository-advisory-package-payload-name-null.json", GitHubRepositoryAdvisoryPackagePayload.class);

        assertThat(decoded.name()).isEqualTo(OptionalNull.ofNull());
    }
}
