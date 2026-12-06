package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUserIssueFieldBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String description;
    private GitHubUserIssueFieldDataType dataType;
    private GitHubUserIssueFieldVisibility visibility;
    private List<GitHubUserIssueFieldOption> options;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubUserIssueFieldBuilder() {}

    public static GitHubUserIssueFieldBuilder builder() {
        return new GitHubUserIssueFieldBuilder();
    }

    public static GitHubUserIssueFieldBuilder builder(final GitHubUserIssueField from) {
        return new GitHubUserIssueFieldBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .description(from.description())
                .dataType(from.dataType())
                .visibility(from.visibility())
                .options(from.options())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubUserIssueFieldBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubUserIssueFieldBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubUserIssueFieldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUserIssueFieldBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUserIssueFieldBuilder dataType(final GitHubUserIssueFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubUserIssueFieldBuilder visibility(final GitHubUserIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUserIssueFieldBuilder options(final List<GitHubUserIssueFieldOption> options) {
        this.options = options;
        return this;
    }

    public GitHubUserIssueFieldBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubUserIssueFieldBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubUserIssueField build() {
        return new GitHubUserIssueField(id, nodeId, name, description, dataType, visibility, options, createdAt, updatedAt);
    }
}
