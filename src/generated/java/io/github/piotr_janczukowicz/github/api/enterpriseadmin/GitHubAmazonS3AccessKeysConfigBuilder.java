package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAmazonS3AccessKeysConfigBuilder {

    private String bucket;
    private String region;
    private String keyId;
    private GitHubAmazonS3AccessKeysConfigAuthenticationType authenticationType;
    private String encryptedSecretKey;
    private String encryptedAccessKeyId;

    private GitHubAmazonS3AccessKeysConfigBuilder() {}

    public static GitHubAmazonS3AccessKeysConfigBuilder builder() {
        return new GitHubAmazonS3AccessKeysConfigBuilder();
    }

    public static GitHubAmazonS3AccessKeysConfigBuilder builder(final GitHubAmazonS3AccessKeysConfig from) {
        return new GitHubAmazonS3AccessKeysConfigBuilder()
                .bucket(from.bucket())
                .region(from.region())
                .keyId(from.keyId())
                .authenticationType(from.authenticationType())
                .encryptedSecretKey(from.encryptedSecretKey())
                .encryptedAccessKeyId(from.encryptedAccessKeyId());
    }

    public GitHubAmazonS3AccessKeysConfigBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitHubAmazonS3AccessKeysConfigBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitHubAmazonS3AccessKeysConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubAmazonS3AccessKeysConfigBuilder authenticationType(final GitHubAmazonS3AccessKeysConfigAuthenticationType authenticationType) {
        this.authenticationType = authenticationType;
        return this;
    }

    public GitHubAmazonS3AccessKeysConfigBuilder encryptedSecretKey(final String encryptedSecretKey) {
        this.encryptedSecretKey = encryptedSecretKey;
        return this;
    }

    public GitHubAmazonS3AccessKeysConfigBuilder encryptedAccessKeyId(final String encryptedAccessKeyId) {
        this.encryptedAccessKeyId = encryptedAccessKeyId;
        return this;
    }

    public GitHubAmazonS3AccessKeysConfig build() {
        return new GitHubAmazonS3AccessKeysConfig(bucket, region, keyId, authenticationType, encryptedSecretKey, encryptedAccessKeyId);
    }
}
