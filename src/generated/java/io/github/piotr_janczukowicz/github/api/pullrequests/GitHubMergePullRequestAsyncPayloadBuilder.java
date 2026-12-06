package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergePullRequestAsyncPayloadBuilder {

    private String commitTitle;
    private String commitMessage;
    private String sha;
    private GitHubPullRequestMergeMethod mergeMethod;
    private GitHubPullRequestMergeAsyncAction mergeAction;
    private Boolean bypassRules;

    private GitHubMergePullRequestAsyncPayloadBuilder() {}

    public static GitHubMergePullRequestAsyncPayloadBuilder builder() {
        return new GitHubMergePullRequestAsyncPayloadBuilder();
    }

    public static GitHubMergePullRequestAsyncPayloadBuilder builder(final GitHubMergePullRequestAsyncPayload from) {
        return new GitHubMergePullRequestAsyncPayloadBuilder()
                .commitTitle(from.commitTitle())
                .commitMessage(from.commitMessage())
                .sha(from.sha())
                .mergeMethod(from.mergeMethod())
                .mergeAction(from.mergeAction())
                .bypassRules(from.bypassRules());
    }

    public GitHubMergePullRequestAsyncPayloadBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubMergePullRequestAsyncPayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubMergePullRequestAsyncPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubMergePullRequestAsyncPayloadBuilder mergeMethod(final GitHubPullRequestMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubMergePullRequestAsyncPayloadBuilder mergeAction(final GitHubPullRequestMergeAsyncAction mergeAction) {
        this.mergeAction = mergeAction;
        return this;
    }

    public GitHubMergePullRequestAsyncPayloadBuilder bypassRules(final Boolean bypassRules) {
        this.bypassRules = bypassRules;
        return this;
    }

    public GitHubMergePullRequestAsyncPayload build() {
        return new GitHubMergePullRequestAsyncPayload(commitTitle, commitMessage, sha, mergeMethod, mergeAction, bypassRules);
    }
}
