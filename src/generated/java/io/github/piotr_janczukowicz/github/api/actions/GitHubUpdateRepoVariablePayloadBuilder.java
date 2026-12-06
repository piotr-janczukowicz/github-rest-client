package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepoVariablePayloadBuilder {

    private String name;
    private String value;

    private GitHubUpdateRepoVariablePayloadBuilder() {}

    public static GitHubUpdateRepoVariablePayloadBuilder builder() {
        return new GitHubUpdateRepoVariablePayloadBuilder();
    }

    public static GitHubUpdateRepoVariablePayloadBuilder builder(final GitHubUpdateRepoVariablePayload from) {
        return new GitHubUpdateRepoVariablePayloadBuilder()
                .name(from.name())
                .value(from.value());
    }

    public GitHubUpdateRepoVariablePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepoVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateRepoVariablePayload build() {
        return new GitHubUpdateRepoVariablePayload(name, value);
    }
}
