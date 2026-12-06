package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubDependabotSecretBuilder {

    private String name;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubDependabotSecretBuilder() {}

    public static GitHubDependabotSecretBuilder builder() {
        return new GitHubDependabotSecretBuilder();
    }

    public static GitHubDependabotSecretBuilder builder(final GitHubDependabotSecret from) {
        return new GitHubDependabotSecretBuilder()
                .name(from.name())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubDependabotSecretBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDependabotSecretBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDependabotSecretBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDependabotSecret build() {
        return new GitHubDependabotSecret(name, createdAt, updatedAt);
    }
}
