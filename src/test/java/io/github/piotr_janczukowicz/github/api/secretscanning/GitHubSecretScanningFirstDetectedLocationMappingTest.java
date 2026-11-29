package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubSecretScanningFirstDetectedLocationMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubSecretScanningFirstDetectedLocation decoded = decode(
                "secret-scanning-first-detected-location-unknown.json",
                GitHubSecretScanningFirstDetectedLocation.class);

        assertThat(decoded).isInstanceOf(GitHubSecretScanningFirstDetectedLocationUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "secret-scanning-first-detected-location-unknown.json",
                GitHubSecretScanningFirstDetectedLocation.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("secret-scanning-first-detected-location-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubSecretScanningFirstDetectedLocationUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("secret-scanning-first-detected-location-unknown.json"));
    }

    private record ListOf(List<GitHubSecretScanningFirstDetectedLocation> items) {}
}
