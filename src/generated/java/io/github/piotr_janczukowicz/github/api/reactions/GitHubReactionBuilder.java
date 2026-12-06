package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubReactionBuilder {

    private long id;
    private String nodeId;
    private GitHubSimpleUser user;
    private GitHubReactionContent content;
    private Instant createdAt;

    private GitHubReactionBuilder() {}

    public static GitHubReactionBuilder builder() {
        return new GitHubReactionBuilder();
    }

    public static GitHubReactionBuilder builder(final GitHubReaction from) {
        return new GitHubReactionBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .user(from.user())
                .content(from.content())
                .createdAt(from.createdAt());
    }

    public GitHubReactionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubReactionBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubReactionBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubReactionBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubReactionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubReaction build() {
        return new GitHubReaction(id, nodeId, user, content, createdAt);
    }
}
