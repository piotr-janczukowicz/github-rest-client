package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubSecretScanningCustomPatternSettingBuilder {

    private String tokenType;
    private OptionalNull<String> customPatternVersion;
    private GitHubSecretScanningCustomPatternPushProtectionSetting pushProtectionSetting;

    private GitHubSecretScanningCustomPatternSettingBuilder() {}

    public static GitHubSecretScanningCustomPatternSettingBuilder builder() {
        return new GitHubSecretScanningCustomPatternSettingBuilder();
    }

    public static GitHubSecretScanningCustomPatternSettingBuilder builder(final GitHubSecretScanningCustomPatternSetting from) {
        return new GitHubSecretScanningCustomPatternSettingBuilder()
                .tokenType(from.tokenType())
                .customPatternVersion(from.customPatternVersion())
                .pushProtectionSetting(from.pushProtectionSetting());
    }

    public GitHubSecretScanningCustomPatternSettingBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitHubSecretScanningCustomPatternSettingBuilder customPatternVersion(final OptionalNull<String> customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningCustomPatternSettingBuilder pushProtectionSetting(final GitHubSecretScanningCustomPatternPushProtectionSetting pushProtectionSetting) {
        this.pushProtectionSetting = pushProtectionSetting;
        return this;
    }

    public GitHubSecretScanningCustomPatternSetting build() {
        return new GitHubSecretScanningCustomPatternSetting(tokenType, customPatternVersion, pushProtectionSetting);
    }
}
