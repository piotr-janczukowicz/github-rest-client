package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergePullRequestPayloadBuilder {

    private String commitTitle;
    private String commitMessage;
    private String sha;
    private GitHubPullRequestMergeMethod mergeMethod;

    private GitHubMergePullRequestPayloadBuilder() {}

    public static GitHubMergePullRequestPayloadBuilder builder() {
        return new GitHubMergePullRequestPayloadBuilder();
    }

    public static GitHubMergePullRequestPayloadBuilder builder(final GitHubMergePullRequestPayload from) {
        return new GitHubMergePullRequestPayloadBuilder()
                .commitTitle(from.commitTitle())
                .commitMessage(from.commitMessage())
                .sha(from.sha())
                .mergeMethod(from.mergeMethod());
    }

    public GitHubMergePullRequestPayloadBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitHubMergePullRequestPayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubMergePullRequestPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubMergePullRequestPayloadBuilder mergeMethod(final GitHubPullRequestMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubMergePullRequestPayload build() {
        return new GitHubMergePullRequestPayload(commitTitle, commitMessage, sha, mergeMethod);
    }
}
