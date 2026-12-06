package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutoMergeBuilder {

    private GitHubSimpleUser enabledBy;
    private GitHubAutoMergeMethod mergeMethod;
    private String commitTitle;
    private String commitMessage;

    private GitHubAutoMergeBuilder() {}

    public static GitHubAutoMergeBuilder builder() {
        return new GitHubAutoMergeBuilder();
    }

    public static GitHubAutoMergeBuilder builder(final GitHubAutoMerge from) {
        return new GitHubAutoMergeBuilder()
                .enabledBy(from.enabledBy())
                .mergeMethod(from.mergeMethod())
                .commitTitle(from.commitTitle())
                .commitMessage(from.commitMessage());
    }

    public GitHubAutoMergeBuilder enabledBy(final GitHubSimpleUser enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }

    public GitHubAutoMergeBuilder mergeMethod(final GitHubAutoMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubAutoMergeBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubAutoMergeBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubAutoMerge build() {
        return new GitHubAutoMerge(enabledBy, mergeMethod, commitTitle, commitMessage);
    }
}
