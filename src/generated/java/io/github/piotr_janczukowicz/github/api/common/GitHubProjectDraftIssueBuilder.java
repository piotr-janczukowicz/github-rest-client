package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubProjectDraftIssueBuilder {

    private long id;
    private String nodeId;
    private String title;
    private String body;
    private GitHubSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubProjectDraftIssueBuilder() {}

    public static GitHubProjectDraftIssueBuilder builder() {
        return new GitHubProjectDraftIssueBuilder();
    }

    public static GitHubProjectDraftIssueBuilder builder(final GitHubProjectDraftIssue from) {
        return new GitHubProjectDraftIssueBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .title(from.title())
                .body(from.body())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubProjectDraftIssueBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectDraftIssueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectDraftIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubProjectDraftIssueBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubProjectDraftIssueBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubProjectDraftIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectDraftIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectDraftIssue build() {
        return new GitHubProjectDraftIssue(id, nodeId, title, body, user, createdAt, updatedAt);
    }
}
