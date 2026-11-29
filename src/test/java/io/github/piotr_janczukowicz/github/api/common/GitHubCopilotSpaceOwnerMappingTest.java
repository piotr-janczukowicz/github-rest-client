package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCopilotSpaceOwnerMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCopilotSpaceOwner decoded =
                decode("copilot-space-owner-unknown.json", GitHubCopilotSpaceOwner.class);

        assertThat(decoded).isInstanceOf(GitHubCopilotSpaceOwnerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("copilot-space-owner-unknown.json", GitHubCopilotSpaceOwner.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("copilot-space-owner-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubCopilotSpaceOwnerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("copilot-space-owner-unknown.json"));
    }

    private record ListOf(List<GitHubCopilotSpaceOwner> items) {}
}
