package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLockIssuePayloadBuilder {

    private GitHubIssueLockReason lockReason;

    private GitHubLockIssuePayloadBuilder() {}

    public static GitHubLockIssuePayloadBuilder builder() {
        return new GitHubLockIssuePayloadBuilder();
    }

    public static GitHubLockIssuePayloadBuilder builder(final GitHubLockIssuePayload from) {
        return new GitHubLockIssuePayloadBuilder()
                .lockReason(from.lockReason());
    }

    public GitHubLockIssuePayloadBuilder lockReason(final GitHubIssueLockReason lockReason) {
        this.lockReason = lockReason;
        return this;
    }

    public GitHubLockIssuePayload build() {
        return new GitHubLockIssuePayload(lockReason);
    }
}
