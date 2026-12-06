package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCheckRunActionBuilder {

    private String label;
    private String description;
    private String identifier;

    private GitHubUpdateCheckRunActionBuilder() {}

    public static GitHubUpdateCheckRunActionBuilder builder() {
        return new GitHubUpdateCheckRunActionBuilder();
    }

    public static GitHubUpdateCheckRunActionBuilder builder(final GitHubUpdateCheckRunAction from) {
        return new GitHubUpdateCheckRunActionBuilder()
                .label(from.label())
                .description(from.description())
                .identifier(from.identifier());
    }

    public GitHubUpdateCheckRunActionBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubUpdateCheckRunActionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateCheckRunActionBuilder identifier(final String identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubUpdateCheckRunAction build() {
        return new GitHubUpdateCheckRunAction(label, description, identifier);
    }
}
