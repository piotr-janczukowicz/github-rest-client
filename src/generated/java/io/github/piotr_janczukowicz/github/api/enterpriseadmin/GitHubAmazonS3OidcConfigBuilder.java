package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAmazonS3OidcConfigBuilder {

    private String bucket;
    private String region;
    private String keyId;
    private GitHubAmazonS3OidcConfigAuthenticationType authenticationType;
    private String arnRole;

    private GitHubAmazonS3OidcConfigBuilder() {}

    public static GitHubAmazonS3OidcConfigBuilder builder() {
        return new GitHubAmazonS3OidcConfigBuilder();
    }

    public static GitHubAmazonS3OidcConfigBuilder builder(final GitHubAmazonS3OidcConfig from) {
        return new GitHubAmazonS3OidcConfigBuilder()
                .bucket(from.bucket())
                .region(from.region())
                .keyId(from.keyId())
                .authenticationType(from.authenticationType())
                .arnRole(from.arnRole());
    }

    public GitHubAmazonS3OidcConfigBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitHubAmazonS3OidcConfigBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitHubAmazonS3OidcConfigBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubAmazonS3OidcConfigBuilder authenticationType(final GitHubAmazonS3OidcConfigAuthenticationType authenticationType) {
        this.authenticationType = authenticationType;
        return this;
    }

    public GitHubAmazonS3OidcConfigBuilder arnRole(final String arnRole) {
        this.arnRole = arnRole;
        return this;
    }

    public GitHubAmazonS3OidcConfig build() {
        return new GitHubAmazonS3OidcConfig(bucket, region, keyId, authenticationType, arnRole);
    }
}
