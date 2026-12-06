package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfigInsecureSsl;

@Generated
public final class GitHubCreateOrgWebhookConfigBuilder {

    private String url;
    private String contentType;
    private String secret;
    private GitHubWebhookConfigInsecureSsl insecureSsl;
    private String username;
    private String password;

    private GitHubCreateOrgWebhookConfigBuilder() {}

    public static GitHubCreateOrgWebhookConfigBuilder builder() {
        return new GitHubCreateOrgWebhookConfigBuilder();
    }

    public static GitHubCreateOrgWebhookConfigBuilder builder(final GitHubCreateOrgWebhookConfig from) {
        return new GitHubCreateOrgWebhookConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .secret(from.secret())
                .insecureSsl(from.insecureSsl())
                .username(from.username())
                .password(from.password());
    }

    public GitHubCreateOrgWebhookConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCreateOrgWebhookConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubCreateOrgWebhookConfigBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubCreateOrgWebhookConfigBuilder insecureSsl(final GitHubWebhookConfigInsecureSsl insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubCreateOrgWebhookConfigBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubCreateOrgWebhookConfigBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitHubCreateOrgWebhookConfig build() {
        return new GitHubCreateOrgWebhookConfig(url, contentType, secret, insecureSsl, username, password);
    }
}
