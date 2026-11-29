package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateCommitStatusPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutTargetUrl_whenItIsNull() {
        final GitHubCreateCommitStatusPayload value = GitHubCreateCommitStatusPayloadBuilder.builder(
                        CommitsCatalogFixtures.createCommitStatusPayload())
                .targetUrl(null)
                .build();
        final JsonNode expected = tree("create-commit-status-payload-target-url-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTargetUrlIsAbsent() {
        final GitHubCreateCommitStatusPayload decoded =
                decode("create-commit-status-payload-target-url-absent.json", GitHubCreateCommitStatusPayload.class);

        assertThat(decoded.targetUrl()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTargetUrlIsOfNull() {
        final GitHubCreateCommitStatusPayload value = GitHubCreateCommitStatusPayloadBuilder.builder(
                        CommitsCatalogFixtures.createCommitStatusPayload())
                .targetUrl(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-commit-status-payload-target-url-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTargetUrlIsJsonNull() {
        final GitHubCreateCommitStatusPayload decoded =
                decode("create-commit-status-payload-target-url-null.json", GitHubCreateCommitStatusPayload.class);

        assertThat(decoded.targetUrl()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateCommitStatusPayload value = GitHubCreateCommitStatusPayloadBuilder.builder(
                        CommitsCatalogFixtures.createCommitStatusPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("create-commit-status-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateCommitStatusPayload decoded =
                decode("create-commit-status-payload-description-absent.json", GitHubCreateCommitStatusPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateCommitStatusPayload value = GitHubCreateCommitStatusPayloadBuilder.builder(
                        CommitsCatalogFixtures.createCommitStatusPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-commit-status-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateCommitStatusPayload decoded =
                decode("create-commit-status-payload-description-null.json", GitHubCreateCommitStatusPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
