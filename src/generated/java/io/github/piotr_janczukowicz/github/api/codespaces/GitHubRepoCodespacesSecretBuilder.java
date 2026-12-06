package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRepoCodespacesSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubRepoCodespacesSecretBuilder() {}

    public static GitHubRepoCodespacesSecretBuilder builder() {
        return new GitHubRepoCodespacesSecretBuilder();
    }

    public static GitHubRepoCodespacesSecretBuilder builder(final GitHubRepoCodespacesSecret from) {
        return new GitHubRepoCodespacesSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubRepoCodespacesSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepoCodespacesSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepoCodespacesSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRepoCodespacesSecret build() {
        return new GitHubRepoCodespacesSecret(name, createdAt, updatedAt);
    }
}
