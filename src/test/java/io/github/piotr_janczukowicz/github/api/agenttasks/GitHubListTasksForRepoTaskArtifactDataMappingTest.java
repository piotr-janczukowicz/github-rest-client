package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubListTasksForRepoTaskArtifactDataMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubListTasksForRepoTaskArtifactData decoded = decode(
                "list-tasks-for-repo-task-artifact-data-unknown.json", GitHubListTasksForRepoTaskArtifactData.class);

        assertThat(decoded).isInstanceOf(GitHubListTasksForRepoTaskArtifactDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "list-tasks-for-repo-task-artifact-data-unknown.json", GitHubListTasksForRepoTaskArtifactData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("list-tasks-for-repo-task-artifact-data-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubListTasksForRepoTaskArtifactDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("list-tasks-for-repo-task-artifact-data-unknown.json"));
    }

    private record ListOf(List<GitHubListTasksForRepoTaskArtifactData> items) {}
}
