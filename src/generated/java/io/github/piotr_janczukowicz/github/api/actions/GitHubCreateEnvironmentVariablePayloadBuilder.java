package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateEnvironmentVariablePayloadBuilder {

    private String name;
    private String value;

    private GitHubCreateEnvironmentVariablePayloadBuilder() {}

    public static GitHubCreateEnvironmentVariablePayloadBuilder builder() {
        return new GitHubCreateEnvironmentVariablePayloadBuilder();
    }

    public static GitHubCreateEnvironmentVariablePayloadBuilder builder(final GitHubCreateEnvironmentVariablePayload from) {
        return new GitHubCreateEnvironmentVariablePayloadBuilder()
                .name(from.name())
                .value(from.value());
    }

    public GitHubCreateEnvironmentVariablePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateEnvironmentVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubCreateEnvironmentVariablePayload build() {
        return new GitHubCreateEnvironmentVariablePayload(name, value);
    }
}
