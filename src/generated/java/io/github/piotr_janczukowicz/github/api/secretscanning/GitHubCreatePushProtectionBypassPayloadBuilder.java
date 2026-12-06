package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePushProtectionBypassPayloadBuilder {

    private GitHubSecretScanningPushProtectionBypassReason reason;
    private String placeholderId;

    private GitHubCreatePushProtectionBypassPayloadBuilder() {}

    public static GitHubCreatePushProtectionBypassPayloadBuilder builder() {
        return new GitHubCreatePushProtectionBypassPayloadBuilder();
    }

    public static GitHubCreatePushProtectionBypassPayloadBuilder builder(final GitHubCreatePushProtectionBypassPayload from) {
        return new GitHubCreatePushProtectionBypassPayloadBuilder()
                .reason(from.reason())
                .placeholderId(from.placeholderId());
    }

    public GitHubCreatePushProtectionBypassPayloadBuilder reason(final GitHubSecretScanningPushProtectionBypassReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubCreatePushProtectionBypassPayloadBuilder placeholderId(final String placeholderId) {
        this.placeholderId = placeholderId;
        return this;
    }

    public GitHubCreatePushProtectionBypassPayload build() {
        return new GitHubCreatePushProtectionBypassPayload(reason, placeholderId);
    }
}
