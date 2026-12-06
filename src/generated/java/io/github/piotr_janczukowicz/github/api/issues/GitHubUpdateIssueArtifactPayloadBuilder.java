package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueArtifactPayloadBuilder {

    private String name;
    private String body;

    private GitHubUpdateIssueArtifactPayloadBuilder() {}

    public static GitHubUpdateIssueArtifactPayloadBuilder builder() {
        return new GitHubUpdateIssueArtifactPayloadBuilder();
    }

    public static GitHubUpdateIssueArtifactPayloadBuilder builder(final GitHubUpdateIssueArtifactPayload from) {
        return new GitHubUpdateIssueArtifactPayloadBuilder()
                .name(from.name())
                .body(from.body());
    }

    public GitHubUpdateIssueArtifactPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIssueArtifactPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateIssueArtifactPayload build() {
        return new GitHubUpdateIssueArtifactPayload(name, body);
    }
}
