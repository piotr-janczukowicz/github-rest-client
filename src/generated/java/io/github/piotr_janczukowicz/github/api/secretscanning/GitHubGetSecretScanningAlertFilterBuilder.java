package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetSecretScanningAlertFilterBuilder {

    private Boolean hideSecret;

    private GitHubGetSecretScanningAlertFilterBuilder() {}

    public static GitHubGetSecretScanningAlertFilterBuilder builder() {
        return new GitHubGetSecretScanningAlertFilterBuilder();
    }

    public static GitHubGetSecretScanningAlertFilterBuilder builder(final GitHubGetSecretScanningAlertFilter from) {
        return new GitHubGetSecretScanningAlertFilterBuilder()
                .hideSecret(from.hideSecret());
    }

    public GitHubGetSecretScanningAlertFilterBuilder hideSecret(final Boolean hideSecret) {
        this.hideSecret = hideSecret;
        return this;
    }

    public GitHubGetSecretScanningAlertFilter build() {
        return new GitHubGetSecretScanningAlertFilter(hideSecret);
    }
}
