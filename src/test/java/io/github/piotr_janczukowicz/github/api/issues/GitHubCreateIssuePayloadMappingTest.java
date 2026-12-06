package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateIssuePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutMilestone_whenItIsNull() {
        final GitHubCreateIssuePayload value = GitHubCreateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssuePayload())
                .milestone(null)
                .build();
        final JsonNode expected = tree("create-issue-payload-milestone-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMilestoneIsAbsent() {
        final GitHubCreateIssuePayload decoded =
                decode("create-issue-payload-milestone-absent.json", GitHubCreateIssuePayload.class);

        assertThat(decoded.milestone()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMilestoneIsOfNull() {
        final GitHubCreateIssuePayload value = GitHubCreateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssuePayload())
                .milestone(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-payload-milestone-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMilestoneIsJsonNull() {
        final GitHubCreateIssuePayload decoded =
                decode("create-issue-payload-milestone-null.json", GitHubCreateIssuePayload.class);

        assertThat(decoded.milestone()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutType_whenItIsNull() {
        final GitHubCreateIssuePayload value = GitHubCreateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssuePayload())
                .type(null)
                .build();
        final JsonNode expected = tree("create-issue-payload-type-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTypeIsAbsent() {
        final GitHubCreateIssuePayload decoded =
                decode("create-issue-payload-type-absent.json", GitHubCreateIssuePayload.class);

        assertThat(decoded.type()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTypeIsOfNull() {
        final GitHubCreateIssuePayload value = GitHubCreateIssuePayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssuePayload())
                .type(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-issue-payload-type-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTypeIsJsonNull() {
        final GitHubCreateIssuePayload decoded =
                decode("create-issue-payload-type-null.json", GitHubCreateIssuePayload.class);

        assertThat(decoded.type()).isEqualTo(OptionalNull.ofNull());
    }
}
