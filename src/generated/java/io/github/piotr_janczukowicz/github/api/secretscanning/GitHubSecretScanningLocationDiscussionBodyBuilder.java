package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationDiscussionBodyBuilder {

    private String discussionBodyUrl;

    private GitHubSecretScanningLocationDiscussionBodyBuilder() {}

    public static GitHubSecretScanningLocationDiscussionBodyBuilder builder() {
        return new GitHubSecretScanningLocationDiscussionBodyBuilder();
    }

    public static GitHubSecretScanningLocationDiscussionBodyBuilder builder(final GitHubSecretScanningLocationDiscussionBody from) {
        return new GitHubSecretScanningLocationDiscussionBodyBuilder()
                .discussionBodyUrl(from.discussionBodyUrl());
    }

    public GitHubSecretScanningLocationDiscussionBodyBuilder discussionBodyUrl(final String discussionBodyUrl) {
        this.discussionBodyUrl = discussionBodyUrl;
        return this;
    }

    public GitHubSecretScanningLocationDiscussionBody build() {
        return new GitHubSecretScanningLocationDiscussionBody(discussionBodyUrl);
    }
}
