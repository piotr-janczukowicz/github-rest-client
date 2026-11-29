package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubIssueUpdateFieldSuggestionValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubIssueUpdateFieldSuggestionValue decoded = decode(
                "issue-update-field-suggestion-value-as-unknown.json", GitHubIssueUpdateFieldSuggestionValue.class);

        assertThat(decoded).isInstanceOf(GitHubIssueUpdateFieldSuggestionValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "issue-update-field-suggestion-value-as-unknown.json", GitHubIssueUpdateFieldSuggestionValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("issue-update-field-suggestion-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubIssueUpdateFieldSuggestionValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("issue-update-field-suggestion-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubIssueUpdateFieldSuggestionValue> items) {}
}
