package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGlobalHookConfigBuilder {

    private String url;
    private String contentType;
    private String insecureSsl;
    private String secret;

    private GitHubGlobalHookConfigBuilder() {}

    public static GitHubGlobalHookConfigBuilder builder() {
        return new GitHubGlobalHookConfigBuilder();
    }

    public static GitHubGlobalHookConfigBuilder builder(final GitHubGlobalHookConfig from) {
        return new GitHubGlobalHookConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .insecureSsl(from.insecureSsl())
                .secret(from.secret());
    }

    public GitHubGlobalHookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGlobalHookConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubGlobalHookConfigBuilder insecureSsl(final String insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubGlobalHookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubGlobalHookConfig build() {
        return new GitHubGlobalHookConfig(url, contentType, insecureSsl, secret);
    }
}
