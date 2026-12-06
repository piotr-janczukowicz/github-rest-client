package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder {

    private String tokenType;
    private OptionalNull<String> customPatternVersion;
    private GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting pushProtectionSetting;

    private GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder() {}

    public static GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder builder() {
        return new GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder();
    }

    public static GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder builder(final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting from) {
        return new GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder()
                .tokenType(from.tokenType())
                .customPatternVersion(from.customPatternVersion())
                .pushProtectionSetting(from.pushProtectionSetting());
    }

    public GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder customPatternVersion(final OptionalNull<String> customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder pushProtectionSetting(final GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting pushProtectionSetting) {
        this.pushProtectionSetting = pushProtectionSetting;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsCustomPatternSetting build() {
        return new GitHubUpdateEnterprisePatternConfigsCustomPatternSetting(tokenType, customPatternVersion, pushProtectionSetting);
    }
}
