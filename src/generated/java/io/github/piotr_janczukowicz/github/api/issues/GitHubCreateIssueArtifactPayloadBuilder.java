package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateIssueArtifactPayloadBuilder {

    private GitHubCreateIssueArtifactType type;
    private String name;
    private String body;

    private GitHubCreateIssueArtifactPayloadBuilder() {}

    public static GitHubCreateIssueArtifactPayloadBuilder builder() {
        return new GitHubCreateIssueArtifactPayloadBuilder();
    }

    public static GitHubCreateIssueArtifactPayloadBuilder builder(final GitHubCreateIssueArtifactPayload from) {
        return new GitHubCreateIssueArtifactPayloadBuilder()
                .type(from.type())
                .name(from.name())
                .body(from.body());
    }

    public GitHubCreateIssueArtifactPayloadBuilder type(final GitHubCreateIssueArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateIssueArtifactPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIssueArtifactPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateIssueArtifactPayload build() {
        return new GitHubCreateIssueArtifactPayload(type, name, body);
    }
}
