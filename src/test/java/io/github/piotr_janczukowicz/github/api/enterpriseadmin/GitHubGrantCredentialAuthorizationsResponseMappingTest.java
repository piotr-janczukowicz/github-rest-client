package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubGrantCredentialAuthorizationsResponseMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubGrantCredentialAuthorizationsResponse decoded = decode(
                "grant-credential-authorizations-response-unknown.json",
                GitHubGrantCredentialAuthorizationsResponse.class);

        assertThat(decoded).isInstanceOf(GitHubGrantCredentialAuthorizationsResponseUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "grant-credential-authorizations-response-unknown.json",
                GitHubGrantCredentialAuthorizationsResponse.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("grant-credential-authorizations-response-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubGrantCredentialAuthorizationsResponseUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("grant-credential-authorizations-response-unknown.json"));
    }

    private record ListOf(List<GitHubGrantCredentialAuthorizationsResponse> items) {}
}
