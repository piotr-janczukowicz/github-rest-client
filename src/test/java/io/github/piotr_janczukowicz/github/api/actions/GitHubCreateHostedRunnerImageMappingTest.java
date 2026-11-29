package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateHostedRunnerImageMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutVersion_whenItIsNull() {
        final GitHubCreateHostedRunnerImage value = GitHubCreateHostedRunnerImageBuilder.builder(
                        ActionsCatalogFixtures.createHostedRunnerImage())
                .version(null)
                .build();
        final JsonNode expected = tree("create-hosted-runner-image-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenVersionIsAbsent() {
        final GitHubCreateHostedRunnerImage decoded =
                decode("create-hosted-runner-image-version-absent.json", GitHubCreateHostedRunnerImage.class);

        assertThat(decoded.version()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenVersionIsOfNull() {
        final GitHubCreateHostedRunnerImage value = GitHubCreateHostedRunnerImageBuilder.builder(
                        ActionsCatalogFixtures.createHostedRunnerImage())
                .version(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-hosted-runner-image-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenVersionIsJsonNull() {
        final GitHubCreateHostedRunnerImage decoded =
                decode("create-hosted-runner-image-version-null.json", GitHubCreateHostedRunnerImage.class);

        assertThat(decoded.version()).isEqualTo(OptionalNull.ofNull());
    }
}
