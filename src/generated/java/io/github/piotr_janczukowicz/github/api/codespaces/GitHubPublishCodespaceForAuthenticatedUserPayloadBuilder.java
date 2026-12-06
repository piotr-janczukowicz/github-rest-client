package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder {

    private String name;
    private Boolean isPrivate;

    private GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder() {}

    public static GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder builder(final GitHubPublishCodespaceForAuthenticatedUserPayload from) {
        return new GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder()
                .name(from.name())
                .isPrivate(from.isPrivate());
    }

    public GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPublishCodespaceForAuthenticatedUserPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubPublishCodespaceForAuthenticatedUserPayload build() {
        return new GitHubPublishCodespaceForAuthenticatedUserPayload(name, isPrivate);
    }
}
