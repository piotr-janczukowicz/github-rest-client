package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateAttestationPayloadBuilder {

    private GitHubCreateAttestationPayloadCreateAttestationBundle bundle;

    private GitHubCreateAttestationPayloadBuilder() {}

    public static GitHubCreateAttestationPayloadBuilder builder() {
        return new GitHubCreateAttestationPayloadBuilder();
    }

    public static GitHubCreateAttestationPayloadBuilder builder(final GitHubCreateAttestationPayload from) {
        return new GitHubCreateAttestationPayloadBuilder()
                .bundle(from.bundle());
    }

    public GitHubCreateAttestationPayloadBuilder bundle(final GitHubCreateAttestationPayloadCreateAttestationBundle bundle) {
        this.bundle = bundle;
        return this;
    }

    public GitHubCreateAttestationPayload build() {
        return new GitHubCreateAttestationPayload(bundle);
    }
}
