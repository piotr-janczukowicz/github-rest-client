package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubRepositoryActivityBuilder {

    private long id;
    private String nodeId;
    private String before;
    private String after;
    private String ref;
    private Instant timestamp;
    private GitHubRepositoryActivityType activityType;
    private GitHubSimpleUser actor;

    private GitHubRepositoryActivityBuilder() {}

    public static GitHubRepositoryActivityBuilder builder() {
        return new GitHubRepositoryActivityBuilder();
    }

    public static GitHubRepositoryActivityBuilder builder(final GitHubRepositoryActivity from) {
        return new GitHubRepositoryActivityBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .before(from.before())
                .after(from.after())
                .ref(from.ref())
                .timestamp(from.timestamp())
                .activityType(from.activityType())
                .actor(from.actor());
    }

    public GitHubRepositoryActivityBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryActivityBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubRepositoryActivityBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubRepositoryActivityBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubRepositoryActivityBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubRepositoryActivityBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubRepositoryActivityBuilder activityType(final GitHubRepositoryActivityType activityType) {
        this.activityType = activityType;
        return this;
    }

    public GitHubRepositoryActivityBuilder actor(final GitHubSimpleUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubRepositoryActivity build() {
        return new GitHubRepositoryActivity(id, nodeId, before, after, ref, timestamp, activityType, actor);
    }
}
