package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubListRepoAutomationTasksTaskArtifactDataMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubListRepoAutomationTasksTaskArtifactData decoded = decode(
                "list-repo-automation-tasks-task-artifact-data-unknown.json",
                GitHubListRepoAutomationTasksTaskArtifactData.class);

        assertThat(decoded).isInstanceOf(GitHubListRepoAutomationTasksTaskArtifactDataUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "list-repo-automation-tasks-task-artifact-data-unknown.json",
                GitHubListRepoAutomationTasksTaskArtifactData.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("list-repo-automation-tasks-task-artifact-data-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubListRepoAutomationTasksTaskArtifactDataUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("list-repo-automation-tasks-task-artifact-data-unknown.json"));
    }

    private record ListOf(List<GitHubListRepoAutomationTasksTaskArtifactData> items) {}
}
