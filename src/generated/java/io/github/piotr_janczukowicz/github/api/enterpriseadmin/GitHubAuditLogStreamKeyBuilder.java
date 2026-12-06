package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAuditLogStreamKeyBuilder {

    private String keyId;
    private String key;

    private GitHubAuditLogStreamKeyBuilder() {}

    public static GitHubAuditLogStreamKeyBuilder builder() {
        return new GitHubAuditLogStreamKeyBuilder();
    }

    public static GitHubAuditLogStreamKeyBuilder builder(final GitHubAuditLogStreamKey from) {
        return new GitHubAuditLogStreamKeyBuilder()
                .keyId(from.keyId())
                .key(from.key());
    }

    public GitHubAuditLogStreamKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubAuditLogStreamKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubAuditLogStreamKey build() {
        return new GitHubAuditLogStreamKey(keyId, key);
    }
}
