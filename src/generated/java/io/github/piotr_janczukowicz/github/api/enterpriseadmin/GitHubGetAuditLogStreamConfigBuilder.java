package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetAuditLogStreamConfigBuilder {

    private long id;
    private String streamType;
    private String streamDetails;
    private boolean enabled;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant pausedAt;

    private GitHubGetAuditLogStreamConfigBuilder() {}

    public static GitHubGetAuditLogStreamConfigBuilder builder() {
        return new GitHubGetAuditLogStreamConfigBuilder();
    }

    public static GitHubGetAuditLogStreamConfigBuilder builder(final GitHubGetAuditLogStreamConfig from) {
        return new GitHubGetAuditLogStreamConfigBuilder()
                .id(from.id())
                .streamType(from.streamType())
                .streamDetails(from.streamDetails())
                .enabled(from.enabled())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .pausedAt(from.pausedAt());
    }

    public GitHubGetAuditLogStreamConfigBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetAuditLogStreamConfigBuilder streamType(final String streamType) {
        this.streamType = streamType;
        return this;
    }

    public GitHubGetAuditLogStreamConfigBuilder streamDetails(final String streamDetails) {
        this.streamDetails = streamDetails;
        return this;
    }

    public GitHubGetAuditLogStreamConfigBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubGetAuditLogStreamConfigBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetAuditLogStreamConfigBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetAuditLogStreamConfigBuilder pausedAt(final Instant pausedAt) {
        this.pausedAt = pausedAt;
        return this;
    }

    public GitHubGetAuditLogStreamConfig build() {
        return new GitHubGetAuditLogStreamConfig(id, streamType, streamDetails, enabled, createdAt, updatedAt, pausedAt);
    }
}
