package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCopilotAssigningTeamMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCopilotAssigningTeam decoded =
                decode("copilot-assigning-team-unknown.json", GitHubCopilotAssigningTeam.class);

        assertThat(decoded).isInstanceOf(GitHubCopilotAssigningTeamUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("copilot-assigning-team-unknown.json", GitHubCopilotAssigningTeam.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("copilot-assigning-team-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubCopilotAssigningTeamUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("copilot-assigning-team-unknown.json"));
    }

    private record ListOf(List<GitHubCopilotAssigningTeam> items) {}
}
