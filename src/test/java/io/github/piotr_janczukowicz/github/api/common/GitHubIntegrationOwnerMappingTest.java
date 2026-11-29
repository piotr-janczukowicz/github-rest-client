package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubIntegrationOwnerMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubIntegrationOwner decoded = decode("integration-owner-unknown.json", GitHubIntegrationOwner.class);

        assertThat(decoded).isInstanceOf(GitHubIntegrationOwnerUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("integration-owner-unknown.json", GitHubIntegrationOwner.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("integration-owner-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubIntegrationOwnerUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("integration-owner-unknown.json"));
    }

    private record ListOf(List<GitHubIntegrationOwner> items) {}
}
