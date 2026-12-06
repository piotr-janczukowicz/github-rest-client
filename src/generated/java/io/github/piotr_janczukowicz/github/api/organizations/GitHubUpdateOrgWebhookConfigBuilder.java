package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfigInsecureSsl;

@Generated
public final class GitHubUpdateOrgWebhookConfigBuilder {

    private String url;
    private String contentType;
    private String secret;
    private GitHubWebhookConfigInsecureSsl insecureSsl;

    private GitHubUpdateOrgWebhookConfigBuilder() {}

    public static GitHubUpdateOrgWebhookConfigBuilder builder() {
        return new GitHubUpdateOrgWebhookConfigBuilder();
    }

    public static GitHubUpdateOrgWebhookConfigBuilder builder(final GitHubUpdateOrgWebhookConfig from) {
        return new GitHubUpdateOrgWebhookConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubUpdateOrgWebhookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubUpdateOrgWebhookConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubUpdateOrgWebhookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubUpdateOrgWebhookConfigBuilder insecureSsl(final GitHubWebhookConfigInsecureSsl insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubUpdateOrgWebhookConfig build() {
        return new GitHubUpdateOrgWebhookConfig(url, contentType, secret, insecureSsl);
    }
}
