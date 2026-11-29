package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubDeploymentPayloadValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubDeploymentPayloadValue decoded =
                decode("deployment-payload-value-as-unknown.json", GitHubDeploymentPayloadValue.class);

        assertThat(decoded).isInstanceOf(GitHubDeploymentPayloadValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("deployment-payload-value-as-unknown.json", GitHubDeploymentPayloadValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("deployment-payload-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubDeploymentPayloadValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("deployment-payload-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubDeploymentPayloadValue> items) {}
}
