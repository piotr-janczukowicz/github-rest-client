package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubActionsVariableBuilder {

    private String name;
    private String value;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubActionsVariableBuilder() {}

    public static GitHubActionsVariableBuilder builder() {
        return new GitHubActionsVariableBuilder();
    }

    public static GitHubActionsVariableBuilder builder(final GitHubActionsVariable from) {
        return new GitHubActionsVariableBuilder()
                .name(from.name())
                .value(from.value())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubActionsVariableBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubActionsVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubActionsVariableBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubActionsVariableBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubActionsVariable build() {
        return new GitHubActionsVariable(name, value, createdAt, updatedAt);
    }
}
