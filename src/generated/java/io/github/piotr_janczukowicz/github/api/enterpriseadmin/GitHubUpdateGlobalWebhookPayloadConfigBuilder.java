package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateGlobalWebhookPayloadConfigBuilder {

    private String url;
    private String contentType;
    private String secret;
    private String insecureSsl;

    private GitHubUpdateGlobalWebhookPayloadConfigBuilder() {}

    public static GitHubUpdateGlobalWebhookPayloadConfigBuilder builder() {
        return new GitHubUpdateGlobalWebhookPayloadConfigBuilder();
    }

    public static GitHubUpdateGlobalWebhookPayloadConfigBuilder builder(final GitHubUpdateGlobalWebhookPayloadConfig from) {
        return new GitHubUpdateGlobalWebhookPayloadConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubUpdateGlobalWebhookPayloadConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayloadConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayloadConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayloadConfigBuilder insecureSsl(final String insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayloadConfig build() {
        return new GitHubUpdateGlobalWebhookPayloadConfig(url, contentType, secret, insecureSsl);
    }
}
