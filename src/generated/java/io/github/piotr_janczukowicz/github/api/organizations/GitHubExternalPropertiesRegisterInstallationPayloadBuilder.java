package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubExternalPropertiesRegisterInstallationPayloadBuilder {

    private Long installationId;
    private String displayName;

    private GitHubExternalPropertiesRegisterInstallationPayloadBuilder() {}

    public static GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder() {
        return new GitHubExternalPropertiesRegisterInstallationPayloadBuilder();
    }

    public static GitHubExternalPropertiesRegisterInstallationPayloadBuilder builder(final GitHubExternalPropertiesRegisterInstallationPayload from) {
        return new GitHubExternalPropertiesRegisterInstallationPayloadBuilder()
                .installationId(from.installationId())
                .displayName(from.displayName());
    }

    public GitHubExternalPropertiesRegisterInstallationPayloadBuilder installationId(final Long installationId) {
        this.installationId = installationId;
        return this;
    }

    public GitHubExternalPropertiesRegisterInstallationPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubExternalPropertiesRegisterInstallationPayload build() {
        return new GitHubExternalPropertiesRegisterInstallationPayload(installationId, displayName);
    }
}
