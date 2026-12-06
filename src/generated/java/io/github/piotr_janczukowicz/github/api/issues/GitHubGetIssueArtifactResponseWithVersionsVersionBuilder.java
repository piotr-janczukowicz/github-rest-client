package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetIssueArtifactResponseWithVersionsVersionBuilder {

    private int version;
    private String name;
    private String body;
    private String bodyHtml;
    private Instant createdAt;
    private GitHubGetIssueArtifactResponseWithVersionsVersionActor actor;

    private GitHubGetIssueArtifactResponseWithVersionsVersionBuilder() {}

    public static GitHubGetIssueArtifactResponseWithVersionsVersionBuilder builder() {
        return new GitHubGetIssueArtifactResponseWithVersionsVersionBuilder();
    }

    public static GitHubGetIssueArtifactResponseWithVersionsVersionBuilder builder(final GitHubGetIssueArtifactResponseWithVersionsVersion from) {
        return new GitHubGetIssueArtifactResponseWithVersionsVersionBuilder()
                .version(from.version())
                .name(from.name())
                .body(from.body())
                .bodyHtml(from.bodyHtml())
                .createdAt(from.createdAt())
                .actor(from.actor());
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionBuilder version(final int version) {
        this.version = version;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersionBuilder actor(final GitHubGetIssueArtifactResponseWithVersionsVersionActor actor) {
        this.actor = actor;
        return this;
    }

    public GitHubGetIssueArtifactResponseWithVersionsVersion build() {
        return new GitHubGetIssueArtifactResponseWithVersionsVersion(version, name, body, bodyHtml, createdAt, actor);
    }
}
