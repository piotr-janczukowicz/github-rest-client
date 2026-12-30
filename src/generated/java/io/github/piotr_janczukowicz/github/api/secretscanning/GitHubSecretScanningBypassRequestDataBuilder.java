package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecretScanningBypassRequestDataBuilder {

    private String secretType;
    private List<GitHubSecretScanningBypassRequestDataLocation> locations;

    private GitHubSecretScanningBypassRequestDataBuilder() {}

    public static GitHubSecretScanningBypassRequestDataBuilder builder() {
        return new GitHubSecretScanningBypassRequestDataBuilder();
    }

    public static GitHubSecretScanningBypassRequestDataBuilder builder(final GitHubSecretScanningBypassRequestData from) {
        return new GitHubSecretScanningBypassRequestDataBuilder()
                .secretType(from.secretType())
                .locations(from.locations());
    }

    public GitHubSecretScanningBypassRequestDataBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataBuilder locations(final List<GitHubSecretScanningBypassRequestDataLocation> locations) {
        this.locations = locations;
        return this;
    }

    public GitHubSecretScanningBypassRequestData build() {
        return new GitHubSecretScanningBypassRequestData(secretType, locations);
    }
}
