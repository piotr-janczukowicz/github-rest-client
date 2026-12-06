package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCheckRunActionBuilder {

    private String label;
    private String description;
    private String identifier;

    private GitHubCreateCheckRunActionBuilder() {}

    public static GitHubCreateCheckRunActionBuilder builder() {
        return new GitHubCreateCheckRunActionBuilder();
    }

    public static GitHubCreateCheckRunActionBuilder builder(final GitHubCreateCheckRunAction from) {
        return new GitHubCreateCheckRunActionBuilder()
                .label(from.label())
                .description(from.description())
                .identifier(from.identifier());
    }

    public GitHubCreateCheckRunActionBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubCreateCheckRunActionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCheckRunActionBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubCreateCheckRunAction build() {
        return new GitHubCreateCheckRunAction(label, description, identifier);
    }
}
