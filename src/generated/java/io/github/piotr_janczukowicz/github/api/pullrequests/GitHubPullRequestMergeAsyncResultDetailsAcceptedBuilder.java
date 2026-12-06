package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder {

    private String message;
    private String uuid;
    private GitHubPullRequestMergeAsyncMethod mergeMethod;
    private GitHubPullRequestMergeAsyncAction mergeAction;
    private String expectedHeadSha;
    private Boolean bypassRules;

    private GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder() {}

    public static GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder builder() {
        return new GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder();
    }

    public static GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder builder(final GitHubPullRequestMergeAsyncResultDetailsAccepted from) {
        return new GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder()
                .message(from.message())
                .uuid(from.uuid())
                .mergeMethod(from.mergeMethod())
                .mergeAction(from.mergeAction())
                .expectedHeadSha(from.expectedHeadSha())
                .bypassRules(from.bypassRules());
    }

    public GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder mergeMethod(final GitHubPullRequestMergeAsyncMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder mergeAction(final GitHubPullRequestMergeAsyncAction mergeAction) {
        this.mergeAction = mergeAction;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder expectedHeadSha(final String expectedHeadSha) {
        this.expectedHeadSha = expectedHeadSha;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsAcceptedBuilder bypassRules(final Boolean bypassRules) {
        this.bypassRules = bypassRules;
        return this;
    }

    public GitHubPullRequestMergeAsyncResultDetailsAccepted build() {
        return new GitHubPullRequestMergeAsyncResultDetailsAccepted(message, uuid, mergeMethod, mergeAction, expectedHeadSha, bypassRules);
    }
}
