package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsGithubSslBuilder {

    private Boolean enabled;
    private String cert;
    private String key;

    private GitHubManageSettingsGithubSslBuilder() {}

    public static GitHubManageSettingsGithubSslBuilder builder() {
        return new GitHubManageSettingsGithubSslBuilder();
    }

    public static GitHubManageSettingsGithubSslBuilder builder(final GitHubManageSettingsGithubSsl from) {
        return new GitHubManageSettingsGithubSslBuilder()
                .enabled(from.enabled())
                .cert(from.cert())
                .key(from.key());
    }

    public GitHubManageSettingsGithubSslBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsGithubSslBuilder cert(final String cert) {
        this.cert = cert;
        return this;
    }

    public GitHubManageSettingsGithubSslBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubManageSettingsGithubSsl build() {
        return new GitHubManageSettingsGithubSsl(enabled, cert, key);
    }
}
