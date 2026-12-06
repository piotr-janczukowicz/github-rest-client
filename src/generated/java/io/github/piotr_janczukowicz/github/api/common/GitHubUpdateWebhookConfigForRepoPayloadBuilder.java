package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateWebhookConfigForRepoPayloadBuilder {

    private String url;
    private String contentType;
    private String secret;
    private GitHubWebhookConfigInsecureSsl insecureSsl;

    private GitHubUpdateWebhookConfigForRepoPayloadBuilder() {}

    public static GitHubUpdateWebhookConfigForRepoPayloadBuilder builder() {
        return new GitHubUpdateWebhookConfigForRepoPayloadBuilder();
    }

    public static GitHubUpdateWebhookConfigForRepoPayloadBuilder builder(final GitHubUpdateWebhookConfigForRepoPayload from) {
        return new GitHubUpdateWebhookConfigForRepoPayloadBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubUpdateWebhookConfigForRepoPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateWebhookConfigForRepoPayloadBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubUpdateWebhookConfigForRepoPayloadBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubUpdateWebhookConfigForRepoPayloadBuilder insecureSsl(final GitHubWebhookConfigInsecureSsl insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubUpdateWebhookConfigForRepoPayload build() {
        return new GitHubUpdateWebhookConfigForRepoPayload(url, contentType, secret, insecureSsl);
    }
}
