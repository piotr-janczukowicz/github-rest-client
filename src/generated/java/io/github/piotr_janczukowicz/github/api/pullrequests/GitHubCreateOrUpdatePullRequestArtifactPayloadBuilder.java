package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder {

    private GitHubCreateOrUpdatePullRequestArtifactType type;
    private String body;
    private String commitOid;

    private GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder() {}

    public static GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder() {
        return new GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder();
    }

    public static GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder(final GitHubCreateOrUpdatePullRequestArtifactPayload from) {
        return new GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder()
                .type(from.type())
                .body(from.body())
                .commitOid(from.commitOid());
    }

    public GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder type(final GitHubCreateOrUpdatePullRequestArtifactType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubCreateOrUpdatePullRequestArtifactPayload build() {
        return new GitHubCreateOrUpdatePullRequestArtifactPayload(type, body, commitOid);
    }
}
