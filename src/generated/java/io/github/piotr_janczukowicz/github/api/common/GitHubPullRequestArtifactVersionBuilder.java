package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPullRequestArtifactVersionBuilder {

    private int version;
    private String name;
    private String body;
    private String commitOid;
    private GitHubPullRequestArtifactVersionActor actor;
    private Instant createdAt;

    private GitHubPullRequestArtifactVersionBuilder() {}

    public static GitHubPullRequestArtifactVersionBuilder builder() {
        return new GitHubPullRequestArtifactVersionBuilder();
    }

    public static GitHubPullRequestArtifactVersionBuilder builder(final GitHubPullRequestArtifactVersion from) {
        return new GitHubPullRequestArtifactVersionBuilder()
                .version(from.version())
                .name(from.name())
                .body(from.body())
                .commitOid(from.commitOid())
                .actor(from.actor())
                .createdAt(from.createdAt());
    }

    public GitHubPullRequestArtifactVersionBuilder version(final int version) {
        this.version = version;
        return this;
    }

    public GitHubPullRequestArtifactVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestArtifactVersionBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestArtifactVersionBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubPullRequestArtifactVersionBuilder actor(final GitHubPullRequestArtifactVersionActor actor) {
        this.actor = actor;
        return this;
    }

    public GitHubPullRequestArtifactVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestArtifactVersion build() {
        return new GitHubPullRequestArtifactVersion(version, name, body, commitOid, actor, createdAt);
    }
}
