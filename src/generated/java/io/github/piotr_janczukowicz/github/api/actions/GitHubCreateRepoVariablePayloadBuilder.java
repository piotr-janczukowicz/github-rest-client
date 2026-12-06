package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepoVariablePayloadBuilder {

    private String name;
    private String value;

    private GitHubCreateRepoVariablePayloadBuilder() {}

    public static GitHubCreateRepoVariablePayloadBuilder builder() {
        return new GitHubCreateRepoVariablePayloadBuilder();
    }

    public static GitHubCreateRepoVariablePayloadBuilder builder(final GitHubCreateRepoVariablePayload from) {
        return new GitHubCreateRepoVariablePayloadBuilder()
                .name(from.name())
                .value(from.value());
    }

    public GitHubCreateRepoVariablePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepoVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubCreateRepoVariablePayload build() {
        return new GitHubCreateRepoVariablePayload(name, value);
    }
}
