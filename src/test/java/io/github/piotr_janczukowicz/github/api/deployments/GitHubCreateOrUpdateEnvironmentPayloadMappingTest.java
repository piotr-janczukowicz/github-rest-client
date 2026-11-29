package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateOrUpdateEnvironmentPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutReviewers_whenItIsNull() {
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .reviewers(null)
                .build();
        final JsonNode expected = tree("create-or-update-environment-payload-reviewers-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenReviewersIsAbsent() {
        final GitHubCreateOrUpdateEnvironmentPayload decoded = decode(
                "create-or-update-environment-payload-reviewers-absent.json",
                GitHubCreateOrUpdateEnvironmentPayload.class);

        assertThat(decoded.reviewers()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenReviewersIsOfNull() {
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .reviewers(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-or-update-environment-payload-reviewers-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenReviewersIsJsonNull() {
        final GitHubCreateOrUpdateEnvironmentPayload decoded = decode(
                "create-or-update-environment-payload-reviewers-null.json",
                GitHubCreateOrUpdateEnvironmentPayload.class);

        assertThat(decoded.reviewers()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutDeploymentBranchPolicy_whenItIsNull() {
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .deploymentBranchPolicy(null)
                .build();
        final JsonNode expected = tree("create-or-update-environment-payload-deployment-branch-policy-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenDeploymentBranchPolicyIsAbsent() {
        final GitHubCreateOrUpdateEnvironmentPayload decoded = decode(
                "create-or-update-environment-payload-deployment-branch-policy-absent.json",
                GitHubCreateOrUpdateEnvironmentPayload.class);

        assertThat(decoded.deploymentBranchPolicy()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenDeploymentBranchPolicyIsOfNull() {
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .deploymentBranchPolicy(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-or-update-environment-payload-deployment-branch-policy-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenDeploymentBranchPolicyIsJsonNull() {
        final GitHubCreateOrUpdateEnvironmentPayload decoded = decode(
                "create-or-update-environment-payload-deployment-branch-policy-null.json",
                GitHubCreateOrUpdateEnvironmentPayload.class);

        assertThat(decoded.deploymentBranchPolicy()).isEqualTo(OptionalNull.ofNull());
    }
}
