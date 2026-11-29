package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateDeploymentPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutDescription_whenItIsNull() {
        final GitHubCreateDeploymentPayload value = GitHubCreateDeploymentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentPayload())
                .description(null)
                .build();
        final JsonNode expected = tree("create-deployment-payload-description-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDescriptionIsAbsent() {
        final GitHubCreateDeploymentPayload decoded =
                decode("create-deployment-payload-description-absent.json", GitHubCreateDeploymentPayload.class);

        assertThat(decoded.description()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDescriptionIsOfNull() {
        final GitHubCreateDeploymentPayload value = GitHubCreateDeploymentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentPayload())
                .description(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-deployment-payload-description-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDescriptionIsJsonNull() {
        final GitHubCreateDeploymentPayload decoded =
                decode("create-deployment-payload-description-null.json", GitHubCreateDeploymentPayload.class);

        assertThat(decoded.description()).isEqualTo(OptionalNull.ofNull());
    }
}
