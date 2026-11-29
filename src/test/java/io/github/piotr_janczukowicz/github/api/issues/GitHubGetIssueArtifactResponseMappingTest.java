package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubGetIssueArtifactResponseMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubGetIssueArtifactResponse decoded =
                decode("get-issue-artifact-response-unknown.json", GitHubGetIssueArtifactResponse.class);

        assertThat(decoded).isInstanceOf(GitHubGetIssueArtifactResponseUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("get-issue-artifact-response-unknown.json", GitHubGetIssueArtifactResponse.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("get-issue-artifact-response-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubGetIssueArtifactResponseUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("get-issue-artifact-response-unknown.json"));
    }

    private record ListOf(List<GitHubGetIssueArtifactResponse> items) {}
}
