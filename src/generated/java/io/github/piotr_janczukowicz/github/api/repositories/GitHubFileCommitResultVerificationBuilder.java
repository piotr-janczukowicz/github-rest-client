package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubFileCommitResultVerificationBuilder {

    private Boolean verified;
    private String reason;
    private String signature;
    private String payload;
    private Instant verifiedAt;

    private GitHubFileCommitResultVerificationBuilder() {}

    public static GitHubFileCommitResultVerificationBuilder builder() {
        return new GitHubFileCommitResultVerificationBuilder();
    }

    public static GitHubFileCommitResultVerificationBuilder builder(final GitHubFileCommitResultVerification from) {
        return new GitHubFileCommitResultVerificationBuilder()
                .verified(from.verified())
                .reason(from.reason())
                .signature(from.signature())
                .payload(from.payload())
                .verifiedAt(from.verifiedAt());
    }

    public GitHubFileCommitResultVerificationBuilder verified(final Boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubFileCommitResultVerificationBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubFileCommitResultVerificationBuilder signature(final String signature) {
        this.signature = signature;
        return this;
    }

    public GitHubFileCommitResultVerificationBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubFileCommitResultVerificationBuilder verifiedAt(final Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public GitHubFileCommitResultVerification build() {
        return new GitHubFileCommitResultVerification(verified, reason, signature, payload, verifiedAt);
    }
}
