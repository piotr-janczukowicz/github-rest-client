package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubScimOperationValueMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubScimOperationValue decoded =
                decode("scim-operation-value-as-unknown.json", GitHubScimOperationValue.class);

        assertThat(decoded).isInstanceOf(GitHubScimOperationValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("scim-operation-value-as-unknown.json", GitHubScimOperationValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("scim-operation-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubScimOperationValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("scim-operation-value-as-unknown.json"));
    }

    private record ListOf(List<GitHubScimOperationValue> items) {}
}
