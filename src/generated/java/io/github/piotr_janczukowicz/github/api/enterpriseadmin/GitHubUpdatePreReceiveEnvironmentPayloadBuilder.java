package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePreReceiveEnvironmentPayloadBuilder {

    private String name;
    private String imageUrl;

    private GitHubUpdatePreReceiveEnvironmentPayloadBuilder() {}

    public static GitHubUpdatePreReceiveEnvironmentPayloadBuilder builder() {
        return new GitHubUpdatePreReceiveEnvironmentPayloadBuilder();
    }

    public static GitHubUpdatePreReceiveEnvironmentPayloadBuilder builder(final GitHubUpdatePreReceiveEnvironmentPayload from) {
        return new GitHubUpdatePreReceiveEnvironmentPayloadBuilder()
                .name(from.name())
                .imageUrl(from.imageUrl());
    }

    public GitHubUpdatePreReceiveEnvironmentPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdatePreReceiveEnvironmentPayloadBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubUpdatePreReceiveEnvironmentPayload build() {
        return new GitHubUpdatePreReceiveEnvironmentPayload(name, imageUrl);
    }
}
