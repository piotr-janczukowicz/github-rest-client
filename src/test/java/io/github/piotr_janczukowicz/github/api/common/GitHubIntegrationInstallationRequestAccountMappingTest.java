package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubIntegrationInstallationRequestAccountMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubIntegrationInstallationRequestAccount decoded = decode(
                "integration-installation-request-account-unknown.json",
                GitHubIntegrationInstallationRequestAccount.class);

        assertThat(decoded).isInstanceOf(GitHubIntegrationInstallationRequestAccountUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "integration-installation-request-account-unknown.json",
                GitHubIntegrationInstallationRequestAccount.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("integration-installation-request-account-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubIntegrationInstallationRequestAccountUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("integration-installation-request-account-unknown.json"));
    }

    private record ListOf(List<GitHubIntegrationInstallationRequestAccount> items) {}
}
