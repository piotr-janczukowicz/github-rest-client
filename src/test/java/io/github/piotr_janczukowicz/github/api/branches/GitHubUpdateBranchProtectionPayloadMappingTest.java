package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateBranchProtectionPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldWriteJsonNull_whenRequiredStatusChecksIsOfNull() {
        final GitHubUpdateBranchProtectionPayload value = GitHubUpdateBranchProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionPayload())
                .requiredStatusChecks(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-branch-protection-payload-required-status-checks-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRequiredStatusChecksIsJsonNull() {
        final GitHubUpdateBranchProtectionPayload decoded = decode(
                "update-branch-protection-payload-required-status-checks-null.json",
                GitHubUpdateBranchProtectionPayload.class);

        assertThat(decoded.requiredStatusChecks()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldWriteJsonNull_whenEnforceAdminsIsOfNull() {
        final GitHubUpdateBranchProtectionPayload value = GitHubUpdateBranchProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionPayload())
                .enforceAdmins(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-branch-protection-payload-enforce-admins-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenEnforceAdminsIsJsonNull() {
        final GitHubUpdateBranchProtectionPayload decoded = decode(
                "update-branch-protection-payload-enforce-admins-null.json", GitHubUpdateBranchProtectionPayload.class);

        assertThat(decoded.enforceAdmins()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldWriteJsonNull_whenRequiredPullRequestReviewsIsOfNull() {
        final GitHubUpdateBranchProtectionPayload value = GitHubUpdateBranchProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionPayload())
                .requiredPullRequestReviews(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-branch-protection-payload-required-pull-request-reviews-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRequiredPullRequestReviewsIsJsonNull() {
        final GitHubUpdateBranchProtectionPayload decoded = decode(
                "update-branch-protection-payload-required-pull-request-reviews-null.json",
                GitHubUpdateBranchProtectionPayload.class);

        assertThat(decoded.requiredPullRequestReviews()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldWriteJsonNull_whenRestrictionsIsOfNull() {
        final GitHubUpdateBranchProtectionPayload value = GitHubUpdateBranchProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionPayload())
                .restrictions(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-branch-protection-payload-restrictions-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRestrictionsIsJsonNull() {
        final GitHubUpdateBranchProtectionPayload decoded = decode(
                "update-branch-protection-payload-restrictions-null.json", GitHubUpdateBranchProtectionPayload.class);

        assertThat(decoded.restrictions()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutAllowForcePushes_whenItIsNull() {
        final GitHubUpdateBranchProtectionPayload value = GitHubUpdateBranchProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionPayload())
                .allowForcePushes(null)
                .build();
        final JsonNode expected = tree("update-branch-protection-payload-allow-force-pushes-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenAllowForcePushesIsAbsent() {
        final GitHubUpdateBranchProtectionPayload decoded = decode(
                "update-branch-protection-payload-allow-force-pushes-absent.json",
                GitHubUpdateBranchProtectionPayload.class);

        assertThat(decoded.allowForcePushes()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenAllowForcePushesIsOfNull() {
        final GitHubUpdateBranchProtectionPayload value = GitHubUpdateBranchProtectionPayloadBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionPayload())
                .allowForcePushes(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-branch-protection-payload-allow-force-pushes-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenAllowForcePushesIsJsonNull() {
        final GitHubUpdateBranchProtectionPayload decoded = decode(
                "update-branch-protection-payload-allow-force-pushes-null.json",
                GitHubUpdateBranchProtectionPayload.class);

        assertThat(decoded.allowForcePushes()).isEqualTo(OptionalNull.ofNull());
    }
}
