package io.github.piotr_janczukowicz.github.api.agenttasks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubListTasksTaskArtifactDataMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubListTasksTaskArtifactData decoded =
                decode("list-tasks-task-artifact-data-unknown.json", GitHubListTasksTaskArtifactData.class);

        assertThat(decoded).isInstanceOf(GitHubListTasksTaskArtifactDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("list-tasks-task-artifact-data-unknown.json", GitHubListTasksTaskArtifactData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("list-tasks-task-artifact-data-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubListTasksTaskArtifactDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("list-tasks-task-artifact-data-unknown.json"));
    }

    private record ListOf(List<GitHubListTasksTaskArtifactData> items) {}
}
