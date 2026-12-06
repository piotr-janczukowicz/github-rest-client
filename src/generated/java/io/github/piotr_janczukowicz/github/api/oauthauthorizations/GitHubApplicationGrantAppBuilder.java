package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubApplicationGrantAppBuilder {

    private String clientId;
    private String name;
    private String url;

    private GitHubApplicationGrantAppBuilder() {}

    public static GitHubApplicationGrantAppBuilder builder() {
        return new GitHubApplicationGrantAppBuilder();
    }

    public static GitHubApplicationGrantAppBuilder builder(final GitHubApplicationGrantApp from) {
        return new GitHubApplicationGrantAppBuilder()
                .clientId(from.clientId())
                .name(from.name())
                .url(from.url());
    }

    public GitHubApplicationGrantAppBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubApplicationGrantAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubApplicationGrantAppBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubApplicationGrantApp build() {
        return new GitHubApplicationGrantApp(clientId, name, url);
    }
}
