package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubContentResultMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubContentResult decoded = decode("content-result-as-unknown.json", GitHubContentResult.class);

        assertThat(decoded).isInstanceOf(GitHubContentResultUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("content-result-as-unknown.json", GitHubContentResult.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("content-result-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubContentResultUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("content-result-as-unknown.json"));
    }

    private record ListOf(List<GitHubContentResult> items) {}
}
