package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueReferenceIssueTypeBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String color;

    private GitHubIssueReferenceIssueTypeBuilder() {}

    public static GitHubIssueReferenceIssueTypeBuilder builder() {
        return new GitHubIssueReferenceIssueTypeBuilder();
    }

    public static GitHubIssueReferenceIssueTypeBuilder builder(final GitHubIssueReferenceIssueType from) {
        return new GitHubIssueReferenceIssueTypeBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .color(from.color());
    }

    public GitHubIssueReferenceIssueTypeBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueReferenceIssueTypeBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueReferenceIssueTypeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueReferenceIssueTypeBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitHubIssueReferenceIssueType build() {
        return new GitHubIssueReferenceIssueType(id, nodeId, name, color);
    }
}
