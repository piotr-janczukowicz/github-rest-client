package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPullRequestArtifactBuilder {

    private long id;
    private int number;
    private String name;
    private String type;
    private String body;
    private GitHubPullRequestArtifactCreator creator;
    private GitHubPullRequestArtifactUpdatedByActor updatedByActor;
    private String commitOid;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubPullRequestArtifactBuilder() {}

    public static GitHubPullRequestArtifactBuilder builder() {
        return new GitHubPullRequestArtifactBuilder();
    }

    public static GitHubPullRequestArtifactBuilder builder(final GitHubPullRequestArtifact from) {
        return new GitHubPullRequestArtifactBuilder()
                .id(from.id())
                .number(from.number())
                .name(from.name())
                .type(from.type())
                .body(from.body())
                .creator(from.creator())
                .updatedByActor(from.updatedByActor())
                .commitOid(from.commitOid())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubPullRequestArtifactBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestArtifactBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestArtifactBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestArtifactBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubPullRequestArtifactBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestArtifactBuilder creator(final GitHubPullRequestArtifactCreator creator) {
        this.creator = creator;
        return this;
    }

    public GitHubPullRequestArtifactBuilder updatedByActor(final GitHubPullRequestArtifactUpdatedByActor updatedByActor) {
        this.updatedByActor = updatedByActor;
        return this;
    }

    public GitHubPullRequestArtifactBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubPullRequestArtifactBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestArtifactBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestArtifact build() {
        return new GitHubPullRequestArtifact(id, number, name, type, body, creator, updatedByActor, commitOid, createdAt, updatedAt);
    }
}
