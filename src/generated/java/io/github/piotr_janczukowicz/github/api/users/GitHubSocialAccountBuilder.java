package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSocialAccountBuilder {

    private String provider;
    private String url;

    private GitHubSocialAccountBuilder() {}

    public static GitHubSocialAccountBuilder builder() {
        return new GitHubSocialAccountBuilder();
    }

    public static GitHubSocialAccountBuilder builder(final GitHubSocialAccount from) {
        return new GitHubSocialAccountBuilder()
                .provider(from.provider())
                .url(from.url());
    }

    public GitHubSocialAccountBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitHubSocialAccountBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSocialAccount build() {
        return new GitHubSocialAccount(provider, url);
    }
}
