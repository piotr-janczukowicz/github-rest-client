package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateIssuePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutTitle_whenItIsNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .title(null)
                .build();
        final JsonNode expected = tree("update-issue-payload-title-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTitleIsAbsent() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-title-absent.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.title()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTitleIsOfNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .title(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-payload-title-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTitleIsJsonNull() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-title-null.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.title()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutBody_whenItIsNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .body(null)
                .build();
        final JsonNode expected = tree("update-issue-payload-body-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenBodyIsAbsent() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-body-absent.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.body()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenBodyIsOfNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .body(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-payload-body-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenBodyIsJsonNull() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-body-null.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.body()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutStateReason_whenItIsNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .stateReason(null)
                .build();
        final JsonNode expected = tree("update-issue-payload-state-reason-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenStateReasonIsAbsent() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-state-reason-absent.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.stateReason()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenStateReasonIsOfNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .stateReason(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-payload-state-reason-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenStateReasonIsJsonNull() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-state-reason-null.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.stateReason()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutMilestone_whenItIsNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .milestone(null)
                .build();
        final JsonNode expected = tree("update-issue-payload-milestone-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMilestoneIsAbsent() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-milestone-absent.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.milestone()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMilestoneIsOfNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .milestone(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-payload-milestone-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMilestoneIsJsonNull() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-milestone-null.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.milestone()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutType_whenItIsNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .type(null)
                .build();
        final JsonNode expected = tree("update-issue-payload-type-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTypeIsAbsent() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-type-absent.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.type()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTypeIsOfNull() {
        final GitHubUpdateIssuePayload value = GitHubUpdateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssuePayload())
                .type(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-issue-payload-type-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTypeIsJsonNull() {
        final GitHubUpdateIssuePayload decoded =
                decode("update-issue-payload-type-null.json", GitHubUpdateIssuePayload.class);

        assertThat(decoded.type()).isEqualTo(OptionalNull.ofNull());
    }
}
