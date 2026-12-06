package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrgHookConfigBuilder {

    private String url;
    private String insecureSsl;
    private String contentType;
    private String secret;

    private GitHubOrgHookConfigBuilder() {}

    public static GitHubOrgHookConfigBuilder builder() {
        return new GitHubOrgHookConfigBuilder();
    }

    public static GitHubOrgHookConfigBuilder builder(final GitHubOrgHookConfig from) {
        return new GitHubOrgHookConfigBuilder()
                .url(from.url())
                .insecureSsl(from.insecureSsl())
                .contentType(from.contentType())
                .secret(from.secret());
    }

    public GitHubOrgHookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrgHookConfigBuilder insecureSsl(final String insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubOrgHookConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubOrgHookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubOrgHookConfig build() {
        return new GitHubOrgHookConfig(url, insecureSsl, contentType, secret);
    }
}
