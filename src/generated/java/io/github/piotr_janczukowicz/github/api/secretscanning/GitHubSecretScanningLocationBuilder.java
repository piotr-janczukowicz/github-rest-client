package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationBuilder {

    private GitHubSecretScanningLocationType type;
    private GitHubSecretScanningLocationDetails details;

    private GitHubSecretScanningLocationBuilder() {}

    public static GitHubSecretScanningLocationBuilder builder() {
        return new GitHubSecretScanningLocationBuilder();
    }

    public static GitHubSecretScanningLocationBuilder builder(final GitHubSecretScanningLocation from) {
        return new GitHubSecretScanningLocationBuilder()
                .type(from.type())
                .details(from.details());
    }

    public GitHubSecretScanningLocationBuilder type(final GitHubSecretScanningLocationType type) {
        this.type = type;
        return this;
    }

    public GitHubSecretScanningLocationBuilder details(final GitHubSecretScanningLocationDetails details) {
        this.details = details;
        return this;
    }

    public GitHubSecretScanningLocation build() {
        return new GitHubSecretScanningLocation(type, details);
    }
}
