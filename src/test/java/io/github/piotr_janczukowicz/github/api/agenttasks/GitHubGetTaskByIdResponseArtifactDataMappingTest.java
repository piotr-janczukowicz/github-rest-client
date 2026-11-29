package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubGetTaskByIdResponseArtifactDataMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubGetTaskByIdResponseArtifactData decoded = decode(
                "get-task-by-id-response-artifact-data-unknown.json", GitHubGetTaskByIdResponseArtifactData.class);

        assertThat(decoded).isInstanceOf(GitHubGetTaskByIdResponseArtifactDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "get-task-by-id-response-artifact-data-unknown.json", GitHubGetTaskByIdResponseArtifactData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("get-task-by-id-response-artifact-data-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubGetTaskByIdResponseArtifactDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("get-task-by-id-response-artifact-data-unknown.json"));
    }

    private record ListOf(List<GitHubGetTaskByIdResponseArtifactData> items) {}
}
