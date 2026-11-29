package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubRepositoryRuleMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubRepositoryRule decoded = decode("repository-rule-unknown.json", GitHubRepositoryRule.class);

        assertThat(decoded).isInstanceOf(GitHubRepositoryRuleUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("repository-rule-unknown.json", GitHubRepositoryRule.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("repository-rule-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubRepositoryRuleUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("repository-rule-unknown.json"));
    }

    private record ListOf(List<GitHubRepositoryRule> items) {}
}
