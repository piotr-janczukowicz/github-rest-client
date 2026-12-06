package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningProviderPatternSettingBuilder {

    private String tokenType;
    private GitHubSecretScanningPatternPushProtectionSetting pushProtectionSetting;

    private GitHubSecretScanningProviderPatternSettingBuilder() {}

    public static GitHubSecretScanningProviderPatternSettingBuilder builder() {
        return new GitHubSecretScanningProviderPatternSettingBuilder();
    }

    public static GitHubSecretScanningProviderPatternSettingBuilder builder(final GitHubSecretScanningProviderPatternSetting from) {
        return new GitHubSecretScanningProviderPatternSettingBuilder()
                .tokenType(from.tokenType())
                .pushProtectionSetting(from.pushProtectionSetting());
    }

    public GitHubSecretScanningProviderPatternSettingBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitHubSecretScanningProviderPatternSettingBuilder pushProtectionSetting(final GitHubSecretScanningPatternPushProtectionSetting pushProtectionSetting) {
        this.pushProtectionSetting = pushProtectionSetting;
        return this;
    }

    public GitHubSecretScanningProviderPatternSetting build() {
        return new GitHubSecretScanningProviderPatternSetting(tokenType, pushProtectionSetting);
    }
}
