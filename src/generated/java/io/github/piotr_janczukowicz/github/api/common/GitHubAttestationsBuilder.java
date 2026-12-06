package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAttestationsBuilder {

    private List<GitHubAttestation> attestations;

    private GitHubAttestationsBuilder() {}

    public static GitHubAttestationsBuilder builder() {
        return new GitHubAttestationsBuilder();
    }

    public static GitHubAttestationsBuilder builder(final GitHubAttestations from) {
        return new GitHubAttestationsBuilder()
                .attestations(from.attestations());
    }

    public GitHubAttestationsBuilder attestations(final List<GitHubAttestation> attestations) {
        this.attestations = attestations;
        return this;
    }

    public GitHubAttestations build() {
        return new GitHubAttestations(attestations);
    }
}
