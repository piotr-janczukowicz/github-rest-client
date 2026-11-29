package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubPagesDeploymentIdMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubPagesDeploymentId decoded =
                decode("pages-deployment-id-as-unknown.json", GitHubPagesDeploymentId.class);

        assertThat(decoded).isInstanceOf(GitHubPagesDeploymentIdUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("pages-deployment-id-as-unknown.json", GitHubPagesDeploymentId.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("pages-deployment-id-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubPagesDeploymentIdUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("pages-deployment-id-as-unknown.json"));
    }

    private record ListOf(List<GitHubPagesDeploymentId> items) {}
}
