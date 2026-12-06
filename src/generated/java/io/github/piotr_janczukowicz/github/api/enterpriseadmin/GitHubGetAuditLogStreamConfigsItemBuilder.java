package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetAuditLogStreamConfigsItemBuilder {

    private Long id;
    private String streamType;
    private String streamDetails;
    private Boolean enabled;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant pausedAt;

    private GitHubGetAuditLogStreamConfigsItemBuilder() {}

    public static GitHubGetAuditLogStreamConfigsItemBuilder builder() {
        return new GitHubGetAuditLogStreamConfigsItemBuilder();
    }

    public static GitHubGetAuditLogStreamConfigsItemBuilder builder(final GitHubGetAuditLogStreamConfigsItem from) {
        return new GitHubGetAuditLogStreamConfigsItemBuilder()
                .id(from.id())
                .streamType(from.streamType())
                .streamDetails(from.streamDetails())
                .enabled(from.enabled())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .pausedAt(from.pausedAt());
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder streamType(final String streamType) {
        this.streamType = streamType;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder streamDetails(final String streamDetails) {
        this.streamDetails = streamDetails;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItemBuilder pausedAt(final Instant pausedAt) {
        this.pausedAt = pausedAt;
        return this;
    }

    public GitHubGetAuditLogStreamConfigsItem build() {
        return new GitHubGetAuditLogStreamConfigsItem(id, streamType, streamDetails, enabled, createdAt, updatedAt, pausedAt);
    }
}
