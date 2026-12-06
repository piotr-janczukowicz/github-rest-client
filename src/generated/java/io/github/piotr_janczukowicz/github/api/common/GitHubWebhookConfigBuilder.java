package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWebhookConfigBuilder {

    private String url;
    private String contentType;
    private String secret;
    private GitHubWebhookConfigInsecureSsl insecureSsl;

    private GitHubWebhookConfigBuilder() {}

    public static GitHubWebhookConfigBuilder builder() {
        return new GitHubWebhookConfigBuilder();
    }

    public static GitHubWebhookConfigBuilder builder(final GitHubWebhookConfig from) {
        return new GitHubWebhookConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubWebhookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubWebhookConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubWebhookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubWebhookConfigBuilder insecureSsl(final GitHubWebhookConfigInsecureSsl insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubWebhookConfig build() {
        return new GitHubWebhookConfig(url, contentType, secret, insecureSsl);
    }
}
