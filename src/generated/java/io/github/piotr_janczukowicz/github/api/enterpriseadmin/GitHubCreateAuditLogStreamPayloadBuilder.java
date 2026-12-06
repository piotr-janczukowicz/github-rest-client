package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateAuditLogStreamPayloadBuilder {

    private boolean enabled;
    private GitHubCreateAuditLogStreamType streamType;
    private GitHubCreateAuditLogStreamVendorSpecific vendorSpecific;

    private GitHubCreateAuditLogStreamPayloadBuilder() {}

    public static GitHubCreateAuditLogStreamPayloadBuilder builder() {
        return new GitHubCreateAuditLogStreamPayloadBuilder();
    }

    public static GitHubCreateAuditLogStreamPayloadBuilder builder(final GitHubCreateAuditLogStreamPayload from) {
        return new GitHubCreateAuditLogStreamPayloadBuilder()
                .enabled(from.enabled())
                .streamType(from.streamType())
                .vendorSpecific(from.vendorSpecific());
    }

    public GitHubCreateAuditLogStreamPayloadBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubCreateAuditLogStreamPayloadBuilder streamType(final GitHubCreateAuditLogStreamType streamType) {
        this.streamType = streamType;
        return this;
    }

    public GitHubCreateAuditLogStreamPayloadBuilder vendorSpecific(final GitHubCreateAuditLogStreamVendorSpecific vendorSpecific) {
        this.vendorSpecific = vendorSpecific;
        return this;
    }

    public GitHubCreateAuditLogStreamPayload build() {
        return new GitHubCreateAuditLogStreamPayload(enabled, streamType, vendorSpecific);
    }
}
