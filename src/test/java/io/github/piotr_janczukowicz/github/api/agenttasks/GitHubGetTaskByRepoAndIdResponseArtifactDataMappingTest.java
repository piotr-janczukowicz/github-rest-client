package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubGetTaskByRepoAndIdResponseArtifactDataMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubGetTaskByRepoAndIdResponseArtifactData decoded = decode(
                "get-task-by-repo-and-id-response-artifact-data-unknown.json",
                GitHubGetTaskByRepoAndIdResponseArtifactData.class);

        assertThat(decoded).isInstanceOf(GitHubGetTaskByRepoAndIdResponseArtifactDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "get-task-by-repo-and-id-response-artifact-data-unknown.json",
                GitHubGetTaskByRepoAndIdResponseArtifactData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("get-task-by-repo-and-id-response-artifact-data-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubGetTaskByRepoAndIdResponseArtifactDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("get-task-by-repo-and-id-response-artifact-data-unknown.json"));
    }

    private record ListOf(List<GitHubGetTaskByRepoAndIdResponseArtifactData> items) {}
}
