package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCreateRepositorySnapshotResponseBuilder {

    private long id;
    private Instant createdAt;
    private String result;
    private String message;

    private GitHubCreateRepositorySnapshotResponseBuilder() {}

    public static GitHubCreateRepositorySnapshotResponseBuilder builder() {
        return new GitHubCreateRepositorySnapshotResponseBuilder();
    }

    public static GitHubCreateRepositorySnapshotResponseBuilder builder(final GitHubCreateRepositorySnapshotResponse from) {
        return new GitHubCreateRepositorySnapshotResponseBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .result(from.result())
                .message(from.message());
    }

    public GitHubCreateRepositorySnapshotResponseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateRepositorySnapshotResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCreateRepositorySnapshotResponseBuilder result(final String result) {
        this.result = result;
        return this;
    }

    public GitHubCreateRepositorySnapshotResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCreateRepositorySnapshotResponse build() {
        return new GitHubCreateRepositorySnapshotResponse(id, createdAt, result, message);
    }
}
