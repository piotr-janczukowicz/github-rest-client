package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIssueFieldBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String description;
    private GitHubIssueFieldDataType dataType;
    private GitHubIssueFieldVisibility visibility;
    private List<GitHubIssueFieldOption> options;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubIssueFieldBuilder() {}

    public static GitHubIssueFieldBuilder builder() {
        return new GitHubIssueFieldBuilder();
    }

    public static GitHubIssueFieldBuilder builder(final GitHubIssueField from) {
        return new GitHubIssueFieldBuilder()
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

    public GitHubIssueFieldBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueFieldBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueFieldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueFieldBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueFieldBuilder dataType(final GitHubIssueFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubIssueFieldBuilder visibility(final GitHubIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubIssueFieldBuilder options(final List<GitHubIssueFieldOption> options) {
        this.options = options;
        return this;
    }

    public GitHubIssueFieldBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueFieldBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueField build() {
        return new GitHubIssueField(id, nodeId, name, description, dataType, visibility, options, createdAt, updatedAt);
    }
}
