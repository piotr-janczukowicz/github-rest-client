package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSplunkConfigBuilder {

    private String domain;
    private int port;
    private String keyId;
    private String encryptedToken;
    private boolean sslVerify;

    private GitHubSplunkConfigBuilder() {}

    public static GitHubSplunkConfigBuilder builder() {
        return new GitHubSplunkConfigBuilder();
    }

    public static GitHubSplunkConfigBuilder builder(final GitHubSplunkConfig from) {
        return new GitHubSplunkConfigBuilder()
                .domain(from.domain())
                .port(from.port())
                .keyId(from.keyId())
                .encryptedToken(from.encryptedToken())
                .sslVerify(from.sslVerify());
    }

    public GitHubSplunkConfigBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubSplunkConfigBuilder port(final int port) {
        this.port = port;
        return this;
    }

    public GitHubSplunkConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubSplunkConfigBuilder encryptedToken(final String encryptedToken) {
        this.encryptedToken = encryptedToken;
        return this;
    }

    public GitHubSplunkConfigBuilder sslVerify(final boolean sslVerify) {
        this.sslVerify = sslVerify;
        return this;
    }

    public GitHubSplunkConfig build() {
        return new GitHubSplunkConfig(domain, port, keyId, encryptedToken, sslVerify);
    }
}
