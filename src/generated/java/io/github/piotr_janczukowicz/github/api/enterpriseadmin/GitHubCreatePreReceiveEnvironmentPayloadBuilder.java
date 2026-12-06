package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePreReceiveEnvironmentPayloadBuilder {

    private String name;
    private String imageUrl;

    private GitHubCreatePreReceiveEnvironmentPayloadBuilder() {}

    public static GitHubCreatePreReceiveEnvironmentPayloadBuilder builder() {
        return new GitHubCreatePreReceiveEnvironmentPayloadBuilder();
    }

    public static GitHubCreatePreReceiveEnvironmentPayloadBuilder builder(final GitHubCreatePreReceiveEnvironmentPayload from) {
        return new GitHubCreatePreReceiveEnvironmentPayloadBuilder()
                .name(from.name())
                .imageUrl(from.imageUrl());
    }

    public GitHubCreatePreReceiveEnvironmentPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreatePreReceiveEnvironmentPayloadBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubCreatePreReceiveEnvironmentPayload build() {
        return new GitHubCreatePreReceiveEnvironmentPayload(name, imageUrl);
    }
}
