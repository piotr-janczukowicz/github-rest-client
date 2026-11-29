package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateHostedRunnerEnterpriseImageMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutVersion_whenItIsNull() {
        final GitHubCreateHostedRunnerEnterpriseImage value = GitHubCreateHostedRunnerEnterpriseImageBuilder.builder(
                        ActionsCatalogFixtures.createHostedRunnerEnterpriseImage())
                .version(null)
                .build();
        final JsonNode expected = tree("create-hosted-runner-enterprise-image-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenVersionIsAbsent() {
        final GitHubCreateHostedRunnerEnterpriseImage decoded = decode(
                "create-hosted-runner-enterprise-image-version-absent.json",
                GitHubCreateHostedRunnerEnterpriseImage.class);

        assertThat(decoded.version()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenVersionIsOfNull() {
        final GitHubCreateHostedRunnerEnterpriseImage value = GitHubCreateHostedRunnerEnterpriseImageBuilder.builder(
                        ActionsCatalogFixtures.createHostedRunnerEnterpriseImage())
                .version(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-hosted-runner-enterprise-image-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenVersionIsJsonNull() {
        final GitHubCreateHostedRunnerEnterpriseImage decoded = decode(
                "create-hosted-runner-enterprise-image-version-null.json",
                GitHubCreateHostedRunnerEnterpriseImage.class);

        assertThat(decoded.version()).isEqualTo(OptionalNull.ofNull());
    }
}
