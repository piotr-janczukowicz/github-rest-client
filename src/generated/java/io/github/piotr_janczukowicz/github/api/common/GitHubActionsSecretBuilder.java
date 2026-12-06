package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubActionsSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubActionsSecretBuilder() {}

    public static GitHubActionsSecretBuilder builder() {
        return new GitHubActionsSecretBuilder();
    }

    public static GitHubActionsSecretBuilder builder(final GitHubActionsSecret from) {
        return new GitHubActionsSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubActionsSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubActionsSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubActionsSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubActionsSecret build() {
        return new GitHubActionsSecret(name, createdAt, updatedAt);
    }
}
