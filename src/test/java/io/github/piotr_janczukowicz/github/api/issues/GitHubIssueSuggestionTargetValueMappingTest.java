package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubIssueSuggestionTargetValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubIssueSuggestionTargetValue decoded =
                decode("issue-suggestion-target-value-as-unknown.json", GitHubIssueSuggestionTargetValue.class);

        assertThat(decoded).isInstanceOf(GitHubIssueSuggestionTargetValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("issue-suggestion-target-value-as-unknown.json", GitHubIssueSuggestionTargetValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("issue-suggestion-target-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubIssueSuggestionTargetValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("issue-suggestion-target-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubIssueSuggestionTargetValue> items) {}
}
