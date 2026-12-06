package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningPatternOverrideBuilder {

    private String tokenType;
    private String customPatternVersion;
    private String slug;
    private String displayName;
    private Integer alertTotal;
    private Integer alertTotalPercentage;
    private Integer falsePositives;
    private Integer falsePositiveRate;
    private Integer bypassRate;
    private GitHubSecretScanningCustomPatternPushProtectionSetting defaultSetting;
    private GitHubSecretScanningPatternPushProtectionSetting enterpriseSetting;
    private GitHubSecretScanningPatternPushProtectionSetting setting;

    private GitHubSecretScanningPatternOverrideBuilder() {}

    public static GitHubSecretScanningPatternOverrideBuilder builder() {
        return new GitHubSecretScanningPatternOverrideBuilder();
    }

    public static GitHubSecretScanningPatternOverrideBuilder builder(final GitHubSecretScanningPatternOverride from) {
        return new GitHubSecretScanningPatternOverrideBuilder()
                .tokenType(from.tokenType())
                .customPatternVersion(from.customPatternVersion())
                .slug(from.slug())
                .displayName(from.displayName())
                .alertTotal(from.alertTotal())
                .alertTotalPercentage(from.alertTotalPercentage())
                .falsePositives(from.falsePositives())
                .falsePositiveRate(from.falsePositiveRate())
                .bypassRate(from.bypassRate())
                .defaultSetting(from.defaultSetting())
                .enterpriseSetting(from.enterpriseSetting())
                .setting(from.setting());
    }

    public GitHubSecretScanningPatternOverrideBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder customPatternVersion(final String customPatternVersion) {
        this.customPatternVersion = customPatternVersion;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder alertTotal(final Integer alertTotal) {
        this.alertTotal = alertTotal;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder alertTotalPercentage(final Integer alertTotalPercentage) {
        this.alertTotalPercentage = alertTotalPercentage;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder falsePositives(final Integer falsePositives) {
        this.falsePositives = falsePositives;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder falsePositiveRate(final Integer falsePositiveRate) {
        this.falsePositiveRate = falsePositiveRate;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder bypassRate(final Integer bypassRate) {
        this.bypassRate = bypassRate;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder defaultSetting(final GitHubSecretScanningCustomPatternPushProtectionSetting defaultSetting) {
        this.defaultSetting = defaultSetting;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder enterpriseSetting(final GitHubSecretScanningPatternPushProtectionSetting enterpriseSetting) {
        this.enterpriseSetting = enterpriseSetting;
        return this;
    }

    public GitHubSecretScanningPatternOverrideBuilder setting(final GitHubSecretScanningPatternPushProtectionSetting setting) {
        this.setting = setting;
        return this;
    }

    public GitHubSecretScanningPatternOverride build() {
        return new GitHubSecretScanningPatternOverride(tokenType, customPatternVersion, slug, displayName, alertTotal, alertTotalPercentage, falsePositives, falsePositiveRate, bypassRate, defaultSetting, enterpriseSetting, setting);
    }
}
