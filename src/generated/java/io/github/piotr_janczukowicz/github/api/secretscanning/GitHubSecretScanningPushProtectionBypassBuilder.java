package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSecretScanningPushProtectionBypassBuilder {

    private GitHubSecretScanningPushProtectionBypassReason reason;
    private Instant expireAt;
    private String tokenType;

    private GitHubSecretScanningPushProtectionBypassBuilder() {}

    public static GitHubSecretScanningPushProtectionBypassBuilder builder() {
        return new GitHubSecretScanningPushProtectionBypassBuilder();
    }

    public static GitHubSecretScanningPushProtectionBypassBuilder builder(final GitHubSecretScanningPushProtectionBypass from) {
        return new GitHubSecretScanningPushProtectionBypassBuilder()
                .reason(from.reason())
                .expireAt(from.expireAt())
                .tokenType(from.tokenType());
    }

    public GitHubSecretScanningPushProtectionBypassBuilder reason(final GitHubSecretScanningPushProtectionBypassReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubSecretScanningPushProtectionBypassBuilder expireAt(final Instant expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public GitHubSecretScanningPushProtectionBypassBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitHubSecretScanningPushProtectionBypass build() {
        return new GitHubSecretScanningPushProtectionBypass(reason, expireAt, tokenType);
    }
}
