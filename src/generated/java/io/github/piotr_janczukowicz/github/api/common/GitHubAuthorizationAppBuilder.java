package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAuthorizationAppBuilder {

    private String clientId;
    private String name;
    private String url;

    private GitHubAuthorizationAppBuilder() {}

    public static GitHubAuthorizationAppBuilder builder() {
        return new GitHubAuthorizationAppBuilder();
    }

    public static GitHubAuthorizationAppBuilder builder(final GitHubAuthorizationApp from) {
        return new GitHubAuthorizationAppBuilder()
                .clientId(from.clientId())
                .name(from.name())
                .url(from.url());
    }

    public GitHubAuthorizationAppBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubAuthorizationAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAuthorizationAppBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubAuthorizationApp build() {
        return new GitHubAuthorizationApp(clientId, name, url);
    }
}
