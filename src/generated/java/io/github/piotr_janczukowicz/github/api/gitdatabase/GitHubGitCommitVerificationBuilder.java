package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGitCommitVerificationBuilder {

    private boolean verified;
    private String reason;
    private String signature;
    private String payload;
    private Instant verifiedAt;

    private GitHubGitCommitVerificationBuilder() {}

    public static GitHubGitCommitVerificationBuilder builder() {
        return new GitHubGitCommitVerificationBuilder();
    }

    public static GitHubGitCommitVerificationBuilder builder(final GitHubGitCommitVerification from) {
        return new GitHubGitCommitVerificationBuilder()
                .verified(from.verified())
                .reason(from.reason())
                .signature(from.signature())
                .payload(from.payload())
                .verifiedAt(from.verifiedAt());
    }

    public GitHubGitCommitVerificationBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubGitCommitVerificationBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubGitCommitVerificationBuilder signature(final String signature) {
        this.signature = signature;
        return this;
    }

    public GitHubGitCommitVerificationBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubGitCommitVerificationBuilder verifiedAt(final Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public GitHubGitCommitVerification build() {
        return new GitHubGitCommitVerification(verified, reason, signature, payload, verifiedAt);
    }
}
