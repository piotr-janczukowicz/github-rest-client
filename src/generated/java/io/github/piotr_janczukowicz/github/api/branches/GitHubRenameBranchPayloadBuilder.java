package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRenameBranchPayloadBuilder {

    private String newName;

    private GitHubRenameBranchPayloadBuilder() {}

    public static GitHubRenameBranchPayloadBuilder builder() {
        return new GitHubRenameBranchPayloadBuilder();
    }

    public static GitHubRenameBranchPayloadBuilder builder(final GitHubRenameBranchPayload from) {
        return new GitHubRenameBranchPayloadBuilder()
                .newName(from.newName());
    }

    public GitHubRenameBranchPayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitHubRenameBranchPayload build() {
        return new GitHubRenameBranchPayload(newName);
    }
}
