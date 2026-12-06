package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergeBranchPayloadBuilder {

    private String base;
    private String head;
    private String commitMessage;

    private GitHubMergeBranchPayloadBuilder() {}

    public static GitHubMergeBranchPayloadBuilder builder() {
        return new GitHubMergeBranchPayloadBuilder();
    }

    public static GitHubMergeBranchPayloadBuilder builder(final GitHubMergeBranchPayload from) {
        return new GitHubMergeBranchPayloadBuilder()
                .base(from.base())
                .head(from.head())
                .commitMessage(from.commitMessage());
    }

    public GitHubMergeBranchPayloadBuilder base(final String base) {
        this.base = base;
        return this;
    }

    public GitHubMergeBranchPayloadBuilder head(final String head) {
        this.head = head;
        return this;
    }

    public GitHubMergeBranchPayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubMergeBranchPayload build() {
        return new GitHubMergeBranchPayload(base, head, commitMessage);
    }
}
