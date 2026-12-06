package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationDiscussionCommentBuilder {

    private String discussionCommentUrl;

    private GitHubSecretScanningLocationDiscussionCommentBuilder() {}

    public static GitHubSecretScanningLocationDiscussionCommentBuilder builder() {
        return new GitHubSecretScanningLocationDiscussionCommentBuilder();
    }

    public static GitHubSecretScanningLocationDiscussionCommentBuilder builder(final GitHubSecretScanningLocationDiscussionComment from) {
        return new GitHubSecretScanningLocationDiscussionCommentBuilder()
                .discussionCommentUrl(from.discussionCommentUrl());
    }

    public GitHubSecretScanningLocationDiscussionCommentBuilder discussionCommentUrl(final String discussionCommentUrl) {
        this.discussionCommentUrl = discussionCommentUrl;
        return this;
    }

    public GitHubSecretScanningLocationDiscussionComment build() {
        return new GitHubSecretScanningLocationDiscussionComment(discussionCommentUrl);
    }
}
