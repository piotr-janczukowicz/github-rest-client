package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationDiscussionTitleBuilder {

    private String discussionTitleUrl;

    private GitHubSecretScanningLocationDiscussionTitleBuilder() {}

    public static GitHubSecretScanningLocationDiscussionTitleBuilder builder() {
        return new GitHubSecretScanningLocationDiscussionTitleBuilder();
    }

    public static GitHubSecretScanningLocationDiscussionTitleBuilder builder(final GitHubSecretScanningLocationDiscussionTitle from) {
        return new GitHubSecretScanningLocationDiscussionTitleBuilder()
                .discussionTitleUrl(from.discussionTitleUrl());
    }

    public GitHubSecretScanningLocationDiscussionTitleBuilder discussionTitleUrl(final String discussionTitleUrl) {
        this.discussionTitleUrl = discussionTitleUrl;
        return this;
    }

    public GitHubSecretScanningLocationDiscussionTitle build() {
        return new GitHubSecretScanningLocationDiscussionTitle(discussionTitleUrl);
    }
}
