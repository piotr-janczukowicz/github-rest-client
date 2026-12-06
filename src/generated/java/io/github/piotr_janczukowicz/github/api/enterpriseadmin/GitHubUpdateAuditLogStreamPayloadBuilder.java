package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateAuditLogStreamPayloadBuilder {

    private boolean enabled;
    private GitHubUpdateAuditLogStreamType streamType;
    private GitHubUpdateAuditLogStreamVendorSpecific vendorSpecific;

    private GitHubUpdateAuditLogStreamPayloadBuilder() {}

    public static GitHubUpdateAuditLogStreamPayloadBuilder builder() {
        return new GitHubUpdateAuditLogStreamPayloadBuilder();
    }

    public static GitHubUpdateAuditLogStreamPayloadBuilder builder(final GitHubUpdateAuditLogStreamPayload from) {
        return new GitHubUpdateAuditLogStreamPayloadBuilder()
                .enabled(from.enabled())
                .streamType(from.streamType())
                .vendorSpecific(from.vendorSpecific());
    }

    public GitHubUpdateAuditLogStreamPayloadBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubUpdateAuditLogStreamPayloadBuilder streamType(final GitHubUpdateAuditLogStreamType streamType) {
        this.streamType = streamType;
        return this;
    }

    public GitHubUpdateAuditLogStreamPayloadBuilder vendorSpecific(final GitHubUpdateAuditLogStreamVendorSpecific vendorSpecific) {
        this.vendorSpecific = vendorSpecific;
        return this;
    }

    public GitHubUpdateAuditLogStreamPayload build() {
        return new GitHubUpdateAuditLogStreamPayload(enabled, streamType, vendorSpecific);
    }
}
