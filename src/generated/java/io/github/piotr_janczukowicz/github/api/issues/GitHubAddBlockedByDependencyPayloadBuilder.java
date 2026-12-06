package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddBlockedByDependencyPayloadBuilder {

    private long issueId;

    private GitHubAddBlockedByDependencyPayloadBuilder() {}

    public static GitHubAddBlockedByDependencyPayloadBuilder builder() {
        return new GitHubAddBlockedByDependencyPayloadBuilder();
    }

    public static GitHubAddBlockedByDependencyPayloadBuilder builder(final GitHubAddBlockedByDependencyPayload from) {
        return new GitHubAddBlockedByDependencyPayloadBuilder()
                .issueId(from.issueId());
    }

    public GitHubAddBlockedByDependencyPayloadBuilder issueId(final long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubAddBlockedByDependencyPayload build() {
        return new GitHubAddBlockedByDependencyPayload(issueId);
    }
}
