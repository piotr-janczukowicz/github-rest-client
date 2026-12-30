package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestArtifactPayloadBuilder {

    private String body;
    private String commitOid;

    private GitHubUpdatePullRequestArtifactPayloadBuilder() {}

    public static GitHubUpdatePullRequestArtifactPayloadBuilder builder() {
        return new GitHubUpdatePullRequestArtifactPayloadBuilder();
    }

    public static GitHubUpdatePullRequestArtifactPayloadBuilder builder(final GitHubUpdatePullRequestArtifactPayload from) {
        return new GitHubUpdatePullRequestArtifactPayloadBuilder()
                .body(from.body())
                .commitOid(from.commitOid());
    }

    public GitHubUpdatePullRequestArtifactPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdatePullRequestArtifactPayloadBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubUpdatePullRequestArtifactPayload build() {
        return new GitHubUpdatePullRequestArtifactPayload(body, commitOid);
    }
}
