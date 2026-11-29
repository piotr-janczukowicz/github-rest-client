package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCopilotSpaceCollaboratorMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCopilotSpaceCollaborator decoded =
                decode("copilot-space-collaborator-unknown.json", GitHubCopilotSpaceCollaborator.class);

        assertThat(decoded).isInstanceOf(GitHubCopilotSpaceCollaboratorUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("copilot-space-collaborator-unknown.json", GitHubCopilotSpaceCollaborator.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("copilot-space-collaborator-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubCopilotSpaceCollaboratorUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("copilot-space-collaborator-unknown.json"));
    }

    private record ListOf(List<GitHubCopilotSpaceCollaborator> items) {}
}
