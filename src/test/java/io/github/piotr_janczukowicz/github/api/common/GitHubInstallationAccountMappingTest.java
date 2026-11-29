package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubInstallationAccountMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubInstallationAccount decoded =
                decode("installation-account-unknown.json", GitHubInstallationAccount.class);

        assertThat(decoded).isInstanceOf(GitHubInstallationAccountUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("installation-account-unknown.json", GitHubInstallationAccount.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("installation-account-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitHubInstallationAccountUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("installation-account-unknown.json"));
    }

    private record ListOf(List<GitHubInstallationAccount> items) {}
}
