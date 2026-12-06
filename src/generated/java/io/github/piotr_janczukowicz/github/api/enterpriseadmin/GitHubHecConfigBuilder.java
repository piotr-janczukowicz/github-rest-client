package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubHecConfigBuilder {

    private String domain;
    private int port;
    private String keyId;
    private String encryptedToken;
    private String path;
    private boolean sslVerify;

    private GitHubHecConfigBuilder() {}

    public static GitHubHecConfigBuilder builder() {
        return new GitHubHecConfigBuilder();
    }

    public static GitHubHecConfigBuilder builder(final GitHubHecConfig from) {
        return new GitHubHecConfigBuilder()
                .domain(from.domain())
                .port(from.port())
                .keyId(from.keyId())
                .encryptedToken(from.encryptedToken())
                .path(from.path())
                .sslVerify(from.sslVerify());
    }

    public GitHubHecConfigBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubHecConfigBuilder port(final int port) {
        this.port = port;
        return this;
    }

    public GitHubHecConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubHecConfigBuilder encryptedToken(final String encryptedToken) {
        this.encryptedToken = encryptedToken;
        return this;
    }

    public GitHubHecConfigBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubHecConfigBuilder sslVerify(final boolean sslVerify) {
        this.sslVerify = sslVerify;
        return this;
    }

    public GitHubHecConfig build() {
        return new GitHubHecConfig(domain, port, keyId, encryptedToken, path, sslVerify);
    }
}
