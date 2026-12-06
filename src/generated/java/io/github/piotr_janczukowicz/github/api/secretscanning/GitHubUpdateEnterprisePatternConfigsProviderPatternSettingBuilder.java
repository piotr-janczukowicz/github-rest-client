package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder {

    private String tokenType;
    private GitHubUpdateEnterprisePatternConfigsPushProtectionSetting pushProtectionSetting;

    private GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder() {}

    public static GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder builder() {
        return new GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder();
    }

    public static GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder builder(final GitHubUpdateEnterprisePatternConfigsProviderPatternSetting from) {
        return new GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder()
                .tokenType(from.tokenType())
                .pushProtectionSetting(from.pushProtectionSetting());
    }

    public GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder pushProtectionSetting(final GitHubUpdateEnterprisePatternConfigsPushProtectionSetting pushProtectionSetting) {
        this.pushProtectionSetting = pushProtectionSetting;
        return this;
    }

    public GitHubUpdateEnterprisePatternConfigsProviderPatternSetting build() {
        return new GitHubUpdateEnterprisePatternConfigsProviderPatternSetting(tokenType, pushProtectionSetting);
    }
}
