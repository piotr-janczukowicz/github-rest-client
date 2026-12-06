package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateReactionPayloadBuilder {

    private GitHubReactionContent content;

    private GitHubCreateReactionPayloadBuilder() {}

    public static GitHubCreateReactionPayloadBuilder builder() {
        return new GitHubCreateReactionPayloadBuilder();
    }

    public static GitHubCreateReactionPayloadBuilder builder(final GitHubCreateReactionPayload from) {
        return new GitHubCreateReactionPayloadBuilder()
                .content(from.content());
    }

    public GitHubCreateReactionPayloadBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubCreateReactionPayload build() {
        return new GitHubCreateReactionPayload(content);
    }
}
