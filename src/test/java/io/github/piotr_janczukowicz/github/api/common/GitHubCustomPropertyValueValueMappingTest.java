package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubCustomPropertyValueValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubCustomPropertyValueValue decoded =
                decode("custom-property-value-value-as-unknown.json", GitHubCustomPropertyValueValue.class);

        assertThat(decoded).isInstanceOf(GitHubCustomPropertyValueValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("custom-property-value-value-as-unknown.json", GitHubCustomPropertyValueValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("custom-property-value-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubCustomPropertyValueValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("custom-property-value-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubCustomPropertyValueValue> items) {}
}
