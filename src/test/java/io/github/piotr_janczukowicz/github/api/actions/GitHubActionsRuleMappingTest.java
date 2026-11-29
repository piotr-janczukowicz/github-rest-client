package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubActionsRuleMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubActionsRule decoded = decode("actions-rule-unknown.json", GitHubActionsRule.class);

        assertThat(decoded).isInstanceOf(GitHubActionsRuleUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("actions-rule-unknown.json", GitHubActionsRule.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("actions-rule-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubActionsRuleUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("actions-rule-unknown.json"));
    }

    private record ListOf(List<GitHubActionsRule> items) {}
}
