package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCustomPropertyBaseDefaultValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCustomPropertyBaseDefaultValue decoded = decode(
                "custom-property-base-default-value-as-unknown.json", GitHubCustomPropertyBaseDefaultValue.class);

        assertThat(decoded).isInstanceOf(GitHubCustomPropertyBaseDefaultValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "custom-property-base-default-value-as-unknown.json", GitHubCustomPropertyBaseDefaultValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("custom-property-base-default-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubCustomPropertyBaseDefaultValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("custom-property-base-default-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubCustomPropertyBaseDefaultValue> items) {}
}
