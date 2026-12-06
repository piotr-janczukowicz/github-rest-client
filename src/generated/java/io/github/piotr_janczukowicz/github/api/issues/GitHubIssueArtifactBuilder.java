package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueArtifactBuilder {

    private long id;
    private String htmlUrl;
    private int number;
    private String type;
    private String name;
    private String body;
    private String bodyHtml;
    private String description;
    private GitHubIssueArtifactCreator creator;
    private GitHubIssueArtifactUpdatedByActor updatedByActor;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubIssueArtifactBuilder() {}

    public static GitHubIssueArtifactBuilder builder() {
        return new GitHubIssueArtifactBuilder();
    }

    public static GitHubIssueArtifactBuilder builder(final GitHubIssueArtifact from) {
        return new GitHubIssueArtifactBuilder()
                .id(from.id())
                .htmlUrl(from.htmlUrl())
                .number(from.number())
                .type(from.type())
                .name(from.name())
                .body(from.body())
                .bodyHtml(from.bodyHtml())
                .description(from.description())
                .creator(from.creator())
                .updatedByActor(from.updatedByActor())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubIssueArtifactBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueArtifactBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubIssueArtifactBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubIssueArtifactBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubIssueArtifactBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueArtifactBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubIssueArtifactBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubIssueArtifactBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueArtifactBuilder creator(final GitHubIssueArtifactCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubIssueArtifactBuilder updatedByActor(final GitHubIssueArtifactUpdatedByActor updatedByActor) {
        this.updatedByActor = updatedByActor;
        return this;
    }

    public GitHubIssueArtifactBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueArtifactBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueArtifact build() {
        return new GitHubIssueArtifact(id, htmlUrl, number, type, name, body, bodyHtml, description, creator, updatedByActor, createdAt, updatedAt);
    }
}
