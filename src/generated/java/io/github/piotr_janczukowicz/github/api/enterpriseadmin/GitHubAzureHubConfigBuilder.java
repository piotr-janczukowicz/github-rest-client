package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAzureHubConfigBuilder {

    private String name;
    private String encryptedConnstring;
    private String keyId;

    private GitHubAzureHubConfigBuilder() {}

    public static GitHubAzureHubConfigBuilder builder() {
        return new GitHubAzureHubConfigBuilder();
    }

    public static GitHubAzureHubConfigBuilder builder(final GitHubAzureHubConfig from) {
        return new GitHubAzureHubConfigBuilder()
                .name(from.name())
                .encryptedConnstring(from.encryptedConnstring())
                .keyId(from.keyId());
    }

    public GitHubAzureHubConfigBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAzureHubConfigBuilder encryptedConnstring(final String encryptedConnstring) {
        this.encryptedConnstring = encryptedConnstring;
        return this;
    }

    public GitHubAzureHubConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubAzureHubConfig build() {
        return new GitHubAzureHubConfig(name, encryptedConnstring, keyId);
    }
}
