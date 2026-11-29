package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreatePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutMilestone_whenItIsNull() {
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .milestone(null)
                .build();
        final JsonNode expected = tree("create-payload-milestone-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenMilestoneIsAbsent() {
        final GitHubCreatePayload decoded = decode("create-payload-milestone-absent.json", GitHubCreatePayload.class);

        assertThat(decoded.milestone()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenMilestoneIsOfNull() {
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .milestone(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-payload-milestone-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenMilestoneIsJsonNull() {
        final GitHubCreatePayload decoded = decode("create-payload-milestone-null.json", GitHubCreatePayload.class);

        assertThat(decoded.milestone()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutType_whenItIsNull() {
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .type(null)
                .build();
        final JsonNode expected = tree("create-payload-type-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenTypeIsAbsent() {
        final GitHubCreatePayload decoded = decode("create-payload-type-absent.json", GitHubCreatePayload.class);

        assertThat(decoded.type()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenTypeIsOfNull() {
        final GitHubCreatePayload value = GitHubCreatePayloadBuilder.builder(IssuesCatalogFixtures.createPayload())
                .type(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-payload-type-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenTypeIsJsonNull() {
        final GitHubCreatePayload decoded = decode("create-payload-type-null.json", GitHubCreatePayload.class);

        assertThat(decoded.type()).isEqualTo(OptionalNull.ofNull());
    }
}
