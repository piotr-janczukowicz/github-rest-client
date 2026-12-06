package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnvironmentVariablePayloadBuilder {

    private String name;
    private String value;

    private GitHubUpdateEnvironmentVariablePayloadBuilder() {}

    public static GitHubUpdateEnvironmentVariablePayloadBuilder builder() {
        return new GitHubUpdateEnvironmentVariablePayloadBuilder();
    }

    public static GitHubUpdateEnvironmentVariablePayloadBuilder builder(final GitHubUpdateEnvironmentVariablePayload from) {
        return new GitHubUpdateEnvironmentVariablePayloadBuilder()
                .name(from.name())
                .value(from.value());
    }

    public GitHubUpdateEnvironmentVariablePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateEnvironmentVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateEnvironmentVariablePayload build() {
        return new GitHubUpdateEnvironmentVariablePayload(name, value);
    }
}
