package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubSetRepositoryRunnerSettingsPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutRunnerGroup_whenItIsNull() {
        final GitHubSetRepositoryRunnerSettingsPayload value = GitHubSetRepositoryRunnerSettingsPayloadBuilder.builder(
                        DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload())
                .runnerGroup(null)
                .build();
        final JsonNode expected = tree("set-repository-runner-settings-payload-runner-group-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRunnerGroupIsAbsent() {
        final GitHubSetRepositoryRunnerSettingsPayload decoded = decode(
                "set-repository-runner-settings-payload-runner-group-absent.json",
                GitHubSetRepositoryRunnerSettingsPayload.class);

        assertThat(decoded.runnerGroup()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRunnerGroupIsOfNull() {
        final GitHubSetRepositoryRunnerSettingsPayload value = GitHubSetRepositoryRunnerSettingsPayloadBuilder.builder(
                        DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload())
                .runnerGroup(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("set-repository-runner-settings-payload-runner-group-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRunnerGroupIsJsonNull() {
        final GitHubSetRepositoryRunnerSettingsPayload decoded = decode(
                "set-repository-runner-settings-payload-runner-group-null.json",
                GitHubSetRepositoryRunnerSettingsPayload.class);

        assertThat(decoded.runnerGroup()).isEqualTo(OptionalNull.ofNull());
    }
}
