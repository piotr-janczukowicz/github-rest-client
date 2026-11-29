package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdatePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutTitle_whenItIsNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .title(null)
                .build();
        final JsonNode expected = tree("update-payload-title-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTitleIsAbsent() {
        final GitHubUpdatePayload decoded = decode("update-payload-title-absent.json", GitHubUpdatePayload.class);

        assertThat(decoded.title()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTitleIsOfNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .title(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-payload-title-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTitleIsJsonNull() {
        final GitHubUpdatePayload decoded = decode("update-payload-title-null.json", GitHubUpdatePayload.class);

        assertThat(decoded.title()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutBody_whenItIsNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .body(null)
                .build();
        final JsonNode expected = tree("update-payload-body-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenBodyIsAbsent() {
        final GitHubUpdatePayload decoded = decode("update-payload-body-absent.json", GitHubUpdatePayload.class);

        assertThat(decoded.body()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenBodyIsOfNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .body(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-payload-body-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenBodyIsJsonNull() {
        final GitHubUpdatePayload decoded = decode("update-payload-body-null.json", GitHubUpdatePayload.class);

        assertThat(decoded.body()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutStateReason_whenItIsNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .stateReason(null)
                .build();
        final JsonNode expected = tree("update-payload-state-reason-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenStateReasonIsAbsent() {
        final GitHubUpdatePayload decoded =
                decode("update-payload-state-reason-absent.json", GitHubUpdatePayload.class);

        assertThat(decoded.stateReason()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenStateReasonIsOfNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .stateReason(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-payload-state-reason-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenStateReasonIsJsonNull() {
        final GitHubUpdatePayload decoded = decode("update-payload-state-reason-null.json", GitHubUpdatePayload.class);

        assertThat(decoded.stateReason()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutMilestone_whenItIsNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .milestone(null)
                .build();
        final JsonNode expected = tree("update-payload-milestone-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMilestoneIsAbsent() {
        final GitHubUpdatePayload decoded = decode("update-payload-milestone-absent.json", GitHubUpdatePayload.class);

        assertThat(decoded.milestone()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMilestoneIsOfNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .milestone(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-payload-milestone-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMilestoneIsJsonNull() {
        final GitHubUpdatePayload decoded = decode("update-payload-milestone-null.json", GitHubUpdatePayload.class);

        assertThat(decoded.milestone()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutType_whenItIsNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .type(null)
                .build();
        final JsonNode expected = tree("update-payload-type-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTypeIsAbsent() {
        final GitHubUpdatePayload decoded = decode("update-payload-type-absent.json", GitHubUpdatePayload.class);

        assertThat(decoded.type()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTypeIsOfNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(IssuesCatalogFixtures.updatePayload())
                .type(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-payload-type-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTypeIsJsonNull() {
        final GitHubUpdatePayload decoded = decode("update-payload-type-null.json", GitHubUpdatePayload.class);

        assertThat(decoded.type()).isEqualTo(OptionalNull.ofNull());
    }
}
