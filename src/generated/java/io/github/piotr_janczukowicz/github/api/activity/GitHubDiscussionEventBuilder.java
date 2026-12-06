package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionEventBuilder {

    private String action;
    private GitHubDiscussion discussion;

    private GitHubDiscussionEventBuilder() {}

    public static GitHubDiscussionEventBuilder builder() {
        return new GitHubDiscussionEventBuilder();
    }

    public static GitHubDiscussionEventBuilder builder(final GitHubDiscussionEvent from) {
        return new GitHubDiscussionEventBuilder()
                .action(from.action())
                .discussion(from.discussion());
    }

    public GitHubDiscussionEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubDiscussionEventBuilder discussion(final GitHubDiscussion discussion) {
        this.discussion = discussion;
        return this;
    }

    public GitHubDiscussionEvent build() {
        return new GitHubDiscussionEvent(action, discussion);
    }
}
