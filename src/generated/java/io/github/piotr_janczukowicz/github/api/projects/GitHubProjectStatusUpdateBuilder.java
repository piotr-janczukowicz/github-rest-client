package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitHubProjectStatusUpdateBuilder {

    private long id;
    private String nodeId;
    private String projectNodeId;
    private GitHubSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubProjectStatus status;
    private LocalDate startDate;
    private LocalDate targetDate;
    private String body;

    private GitHubProjectStatusUpdateBuilder() {}

    public static GitHubProjectStatusUpdateBuilder builder() {
        return new GitHubProjectStatusUpdateBuilder();
    }

    public static GitHubProjectStatusUpdateBuilder builder(final GitHubProjectStatusUpdate from) {
        return new GitHubProjectStatusUpdateBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .projectNodeId(from.projectNodeId())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .status(from.status())
                .startDate(from.startDate())
                .targetDate(from.targetDate())
                .body(from.body());
    }

    public GitHubProjectStatusUpdateBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder projectNodeId(final String projectNodeId) {
        this.projectNodeId = projectNodeId;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder status(final GitHubProjectStatus status) {
        this.status = status;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder targetDate(final LocalDate targetDate) {
        this.targetDate = targetDate;
        return this;
    }

    public GitHubProjectStatusUpdateBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubProjectStatusUpdate build() {
        return new GitHubProjectStatusUpdate(id, nodeId, projectNodeId, creator, createdAt, updatedAt, status, startDate, targetDate, body);
    }
}
