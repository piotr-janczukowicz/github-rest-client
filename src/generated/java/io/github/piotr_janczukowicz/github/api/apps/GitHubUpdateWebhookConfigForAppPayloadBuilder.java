package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfigInsecureSsl;

@Generated
public final class GitHubUpdateWebhookConfigForAppPayloadBuilder {

    private String url;
    private String contentType;
    private String secret;
    private GitHubWebhookConfigInsecureSsl insecureSsl;

    private GitHubUpdateWebhookConfigForAppPayloadBuilder() {}

    public static GitHubUpdateWebhookConfigForAppPayloadBuilder builder() {
        return new GitHubUpdateWebhookConfigForAppPayloadBuilder();
    }

    public static GitHubUpdateWebhookConfigForAppPayloadBuilder builder(final GitHubUpdateWebhookConfigForAppPayload from) {
        return new GitHubUpdateWebhookConfigForAppPayloadBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubUpdateWebhookConfigForAppPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateWebhookConfigForAppPayloadBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubUpdateWebhookConfigForAppPayloadBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubUpdateWebhookConfigForAppPayloadBuilder insecureSsl(final GitHubWebhookConfigInsecureSsl insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubUpdateWebhookConfigForAppPayload build() {
        return new GitHubUpdateWebhookConfigForAppPayload(url, contentType, secret, insecureSsl);
    }
}
