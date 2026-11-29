package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubRepositoryRuleDetailedMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubRepositoryRuleDetailed decoded =
                decode("repository-rule-detailed-unknown.json", GitHubRepositoryRuleDetailed.class);

        assertThat(decoded).isInstanceOf(GitHubRepositoryRuleDetailedUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("repository-rule-detailed-unknown.json", GitHubRepositoryRuleDetailed.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("repository-rule-detailed-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubRepositoryRuleDetailedUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("repository-rule-detailed-unknown.json"));
    }

    private record ListOf(List<GitHubRepositoryRuleDetailed> items) {}
}
