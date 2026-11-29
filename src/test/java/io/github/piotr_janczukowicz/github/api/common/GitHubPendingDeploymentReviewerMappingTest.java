package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubPendingDeploymentReviewerMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubPendingDeploymentReviewer decoded =
                decode("pending-deployment-reviewer-unknown.json", GitHubPendingDeploymentReviewer.class);

        assertThat(decoded).isInstanceOf(GitHubPendingDeploymentReviewerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pending-deployment-reviewer-unknown.json", GitHubPendingDeploymentReviewer.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pending-deployment-reviewer-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubPendingDeploymentReviewerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pending-deployment-reviewer-unknown.json"));
    }

    private record ListOf(List<GitHubPendingDeploymentReviewer> items) {}
}
