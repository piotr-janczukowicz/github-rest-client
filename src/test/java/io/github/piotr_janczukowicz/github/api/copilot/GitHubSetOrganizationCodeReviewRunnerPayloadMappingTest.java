package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubSetOrganizationCodeReviewRunnerPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutRunnerLabels_whenItIsNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerLabels(null)
                        .build();
        final JsonNode expected = tree("set-organization-code-review-runner-payload-runner-labels-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRunnerLabelsIsAbsent() {
        final GitHubSetOrganizationCodeReviewRunnerPayload decoded = decode(
                "set-organization-code-review-runner-payload-runner-labels-absent.json",
                GitHubSetOrganizationCodeReviewRunnerPayload.class);

        assertThat(decoded.runnerLabels()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRunnerLabelsIsOfNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerLabels(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("set-organization-code-review-runner-payload-runner-labels-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRunnerLabelsIsJsonNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload decoded = decode(
                "set-organization-code-review-runner-payload-runner-labels-null.json",
                GitHubSetOrganizationCodeReviewRunnerPayload.class);

        assertThat(decoded.runnerLabels()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutRunnerGroupName_whenItIsNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerGroupName(null)
                        .build();
        final JsonNode expected = tree("set-organization-code-review-runner-payload-runner-group-name-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRunnerGroupNameIsAbsent() {
        final GitHubSetOrganizationCodeReviewRunnerPayload decoded = decode(
                "set-organization-code-review-runner-payload-runner-group-name-absent.json",
                GitHubSetOrganizationCodeReviewRunnerPayload.class);

        assertThat(decoded.runnerGroupName()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRunnerGroupNameIsOfNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload value =
                GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(
                                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload())
                        .runnerGroupName(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("set-organization-code-review-runner-payload-runner-group-name-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRunnerGroupNameIsJsonNull() {
        final GitHubSetOrganizationCodeReviewRunnerPayload decoded = decode(
                "set-organization-code-review-runner-payload-runner-group-name-null.json",
                GitHubSetOrganizationCodeReviewRunnerPayload.class);

        assertThat(decoded.runnerGroupName()).isEqualTo(OptionalNull.ofNull());
    }
}
