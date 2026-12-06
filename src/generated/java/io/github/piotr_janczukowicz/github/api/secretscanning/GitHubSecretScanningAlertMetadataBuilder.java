package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningAlertMetadataBuilder {

    private String key;
    private String value;

    private GitHubSecretScanningAlertMetadataBuilder() {}

    public static GitHubSecretScanningAlertMetadataBuilder builder() {
        return new GitHubSecretScanningAlertMetadataBuilder();
    }

    public static GitHubSecretScanningAlertMetadataBuilder builder(final GitHubSecretScanningAlertMetadata from) {
        return new GitHubSecretScanningAlertMetadataBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitHubSecretScanningAlertMetadataBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubSecretScanningAlertMetadataBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubSecretScanningAlertMetadata build() {
        return new GitHubSecretScanningAlertMetadata(key, value);
    }
}
