package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubLicenseInfoSeatsAvailableMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubLicenseInfoSeatsAvailable decoded =
                decode("license-info-seats-available-as-unknown.json", GitHubLicenseInfoSeatsAvailable.class);

        assertThat(decoded).isInstanceOf(GitHubLicenseInfoSeatsAvailableUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("license-info-seats-available-as-unknown.json", GitHubLicenseInfoSeatsAvailable.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("license-info-seats-available-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubLicenseInfoSeatsAvailableUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("license-info-seats-available-as-unknown.json"));
    }

    private record ListOf(List<GitHubLicenseInfoSeatsAvailable> items) {}
}
