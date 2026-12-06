package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubTimelineVerificationBuilder {

    private boolean verified;
    private String reason;
    private String signature;
    private String payload;
    private Instant verifiedAt;

    private GitHubTimelineVerificationBuilder() {}

    public static GitHubTimelineVerificationBuilder builder() {
        return new GitHubTimelineVerificationBuilder();
    }

    public static GitHubTimelineVerificationBuilder builder(final GitHubTimelineVerification from) {
        return new GitHubTimelineVerificationBuilder()
                .verified(from.verified())
                .reason(from.reason())
                .signature(from.signature())
                .payload(from.payload())
                .verifiedAt(from.verifiedAt());
    }

    public GitHubTimelineVerificationBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubTimelineVerificationBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubTimelineVerificationBuilder signature(final String signature) {
        this.signature = signature;
        return this;
    }

    public GitHubTimelineVerificationBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubTimelineVerificationBuilder verifiedAt(final Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public GitHubTimelineVerification build() {
        return new GitHubTimelineVerification(verified, reason, signature, payload, verifiedAt);
    }
}
