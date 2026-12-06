package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGoogleCloudConfigBuilder {

    private String bucket;
    private String keyId;
    private String encryptedJsonCredentials;

    private GitHubGoogleCloudConfigBuilder() {}

    public static GitHubGoogleCloudConfigBuilder builder() {
        return new GitHubGoogleCloudConfigBuilder();
    }

    public static GitHubGoogleCloudConfigBuilder builder(final GitHubGoogleCloudConfig from) {
        return new GitHubGoogleCloudConfigBuilder()
                .bucket(from.bucket())
                .keyId(from.keyId())
                .encryptedJsonCredentials(from.encryptedJsonCredentials());
    }

    public GitHubGoogleCloudConfigBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitHubGoogleCloudConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubGoogleCloudConfigBuilder encryptedJsonCredentials(final String encryptedJsonCredentials) {
        this.encryptedJsonCredentials = encryptedJsonCredentials;
        return this;
    }

    public GitHubGoogleCloudConfig build() {
        return new GitHubGoogleCloudConfig(bucket, keyId, encryptedJsonCredentials);
    }
}
