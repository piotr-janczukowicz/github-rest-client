package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubIssueFieldValueValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubIssueFieldValueValue decoded =
                decode("issue-field-value-value-as-unknown.json", GitHubIssueFieldValueValue.class);

        assertThat(decoded).isInstanceOf(GitHubIssueFieldValueValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("issue-field-value-value-as-unknown.json", GitHubIssueFieldValueValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("issue-field-value-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubIssueFieldValueValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("issue-field-value-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubIssueFieldValueValue> items) {}
}
