package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCustomPropertyDefaultValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCustomPropertyDefaultValue decoded =
                decode("custom-property-default-value-as-unknown.json", GitHubCustomPropertyDefaultValue.class);

        assertThat(decoded).isInstanceOf(GitHubCustomPropertyDefaultValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("custom-property-default-value-as-unknown.json", GitHubCustomPropertyDefaultValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("custom-property-default-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubCustomPropertyDefaultValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("custom-property-default-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubCustomPropertyDefaultValue> items) {}
}
