package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAzureBlobConfigBuilder {

    private String keyId;
    private String encryptedSasUrl;
    private String container;

    private GitHubAzureBlobConfigBuilder() {}

    public static GitHubAzureBlobConfigBuilder builder() {
        return new GitHubAzureBlobConfigBuilder();
    }

    public static GitHubAzureBlobConfigBuilder builder(final GitHubAzureBlobConfig from) {
        return new GitHubAzureBlobConfigBuilder()
                .keyId(from.keyId())
                .encryptedSasUrl(from.encryptedSasUrl())
                .container(from.container());
    }

    public GitHubAzureBlobConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubAzureBlobConfigBuilder encryptedSasUrl(final String encryptedSasUrl) {
        this.encryptedSasUrl = encryptedSasUrl;
        return this;
    }

    public GitHubAzureBlobConfigBuilder container(final String container) {
        this.container = container;
        return this;
    }

    public GitHubAzureBlobConfig build() {
        return new GitHubAzureBlobConfig(keyId, encryptedSasUrl, container);
    }
}
