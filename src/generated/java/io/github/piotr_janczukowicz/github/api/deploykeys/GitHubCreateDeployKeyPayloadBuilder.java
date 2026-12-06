package io.github.piotr_janczukowicz.github.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDeployKeyPayloadBuilder {

    private String title;
    private String key;
    private Boolean readOnly;

    private GitHubCreateDeployKeyPayloadBuilder() {}

    public static GitHubCreateDeployKeyPayloadBuilder builder() {
        return new GitHubCreateDeployKeyPayloadBuilder();
    }

    public static GitHubCreateDeployKeyPayloadBuilder builder(final GitHubCreateDeployKeyPayload from) {
        return new GitHubCreateDeployKeyPayloadBuilder()
                .title(from.title())
                .key(from.key())
                .readOnly(from.readOnly());
    }

    public GitHubCreateDeployKeyPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateDeployKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCreateDeployKeyPayloadBuilder readOnly(final Boolean readOnly) {
        this.readOnly = readOnly;
        return this;
    }

    public GitHubCreateDeployKeyPayload build() {
        return new GitHubCreateDeployKeyPayload(title, key, readOnly);
    }
}
