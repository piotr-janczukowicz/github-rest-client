package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubEnvironmentReviewerMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubEnvironmentReviewer decoded =
                decode("environment-reviewer-unknown.json", GitHubEnvironmentReviewer.class);

        assertThat(decoded).isInstanceOf(GitHubEnvironmentReviewerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("environment-reviewer-unknown.json", GitHubEnvironmentReviewer.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("environment-reviewer-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubEnvironmentReviewerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("environment-reviewer-unknown.json"));
    }

    private record ListOf(List<GitHubEnvironmentReviewer> items) {}
}
