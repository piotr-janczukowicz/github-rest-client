package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateReactionForReleasePayloadBuilder {

    private GitHubReleaseReactionContent content;

    private GitHubCreateReactionForReleasePayloadBuilder() {}

    public static GitHubCreateReactionForReleasePayloadBuilder builder() {
        return new GitHubCreateReactionForReleasePayloadBuilder();
    }

    public static GitHubCreateReactionForReleasePayloadBuilder builder(final GitHubCreateReactionForReleasePayload from) {
        return new GitHubCreateReactionForReleasePayloadBuilder()
                .content(from.content());
    }

    public GitHubCreateReactionForReleasePayloadBuilder content(final GitHubReleaseReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubCreateReactionForReleasePayload build() {
        return new GitHubCreateReactionForReleasePayload(content);
    }
}
