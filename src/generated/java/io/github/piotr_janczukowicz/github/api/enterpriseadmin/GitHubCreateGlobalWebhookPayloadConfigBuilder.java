package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateGlobalWebhookPayloadConfigBuilder {

    private String url;
    private String contentType;
    private String secret;
    private String insecureSsl;

    private GitHubCreateGlobalWebhookPayloadConfigBuilder() {}

    public static GitHubCreateGlobalWebhookPayloadConfigBuilder builder() {
        return new GitHubCreateGlobalWebhookPayloadConfigBuilder();
    }

    public static GitHubCreateGlobalWebhookPayloadConfigBuilder builder(final GitHubCreateGlobalWebhookPayloadConfig from) {
        return new GitHubCreateGlobalWebhookPayloadConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubCreateGlobalWebhookPayloadConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadConfigBuilder insecureSsl(final String insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadConfig build() {
        return new GitHubCreateGlobalWebhookPayloadConfig(url, contentType, secret, insecureSsl);
    }
}
