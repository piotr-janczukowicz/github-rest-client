package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDatadogConfigBuilder {

    private String encryptedToken;
    private GitHubDatadogConfigSite site;
    private String keyId;

    private GitHubDatadogConfigBuilder() {}

    public static GitHubDatadogConfigBuilder builder() {
        return new GitHubDatadogConfigBuilder();
    }

    public static GitHubDatadogConfigBuilder builder(final GitHubDatadogConfig from) {
        return new GitHubDatadogConfigBuilder()
                .encryptedToken(from.encryptedToken())
                .site(from.site())
                .keyId(from.keyId());
    }

    public GitHubDatadogConfigBuilder encryptedToken(final String encryptedToken) {
        this.encryptedToken = encryptedToken;
        return this;
    }

    public GitHubDatadogConfigBuilder site(final GitHubDatadogConfigSite site) {
        this.site = site;
        return this;
    }

    public GitHubDatadogConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubDatadogConfig build() {
        return new GitHubDatadogConfig(encryptedToken, site, keyId);
    }
}
