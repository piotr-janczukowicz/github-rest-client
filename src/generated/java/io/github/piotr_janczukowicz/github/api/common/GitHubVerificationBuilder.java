package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubVerificationBuilder {

    private boolean verified;
    private String reason;
    private String payload;
    private String signature;
    private Instant verifiedAt;

    private GitHubVerificationBuilder() {}

    public static GitHubVerificationBuilder builder() {
        return new GitHubVerificationBuilder();
    }

    public static GitHubVerificationBuilder builder(final GitHubVerification from) {
        return new GitHubVerificationBuilder()
                .verified(from.verified())
                .reason(from.reason())
                .payload(from.payload())
                .signature(from.signature())
                .verifiedAt(from.verifiedAt());
    }

    public GitHubVerificationBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubVerificationBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubVerificationBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubVerificationBuilder signature(final String signature) {
        this.signature = signature;
        return this;
    }

    public GitHubVerificationBuilder verifiedAt(final Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public GitHubVerification build() {
        return new GitHubVerification(verified, reason, payload, signature, verifiedAt);
    }
}
