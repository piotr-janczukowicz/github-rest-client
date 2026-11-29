package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCreateTaskInRepoResponseArtifactDataMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCreateTaskInRepoResponseArtifactData decoded = decode(
                "create-task-in-repo-response-artifact-data-unknown.json",
                GitHubCreateTaskInRepoResponseArtifactData.class);

        assertThat(decoded).isInstanceOf(GitHubCreateTaskInRepoResponseArtifactDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "create-task-in-repo-response-artifact-data-unknown.json",
                GitHubCreateTaskInRepoResponseArtifactData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("create-task-in-repo-response-artifact-data-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubCreateTaskInRepoResponseArtifactDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("create-task-in-repo-response-artifact-data-unknown.json"));
    }

    private record ListOf(List<GitHubCreateTaskInRepoResponseArtifactData> items) {}
}
