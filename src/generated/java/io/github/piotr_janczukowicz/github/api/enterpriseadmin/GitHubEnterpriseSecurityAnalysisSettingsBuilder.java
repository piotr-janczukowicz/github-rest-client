package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseSecurityAnalysisSettingsBuilder {

    private boolean advancedSecurityEnabledForNewRepositories;
    private Boolean advancedSecurityEnabledForNewUserNamespaceRepositories;
    private boolean dependabotAlertsEnabledForNewRepositories;
    private boolean secretScanningEnabledForNewRepositories;
    private boolean secretScanningPushProtectionEnabledForNewRepositories;
    private String secretScanningPushProtectionCustomLink;
    private Boolean secretScanningNonProviderPatternsEnabledForNewRepositories;
    private Boolean secretScanningValidityChecksEnabled;

    private GitHubEnterpriseSecurityAnalysisSettingsBuilder() {}

    public static GitHubEnterpriseSecurityAnalysisSettingsBuilder builder() {
        return new GitHubEnterpriseSecurityAnalysisSettingsBuilder();
    }

    public static GitHubEnterpriseSecurityAnalysisSettingsBuilder builder(final GitHubEnterpriseSecurityAnalysisSettings from) {
        return new GitHubEnterpriseSecurityAnalysisSettingsBuilder()
                .advancedSecurityEnabledForNewRepositories(from.advancedSecurityEnabledForNewRepositories())
                .advancedSecurityEnabledForNewUserNamespaceRepositories(from.advancedSecurityEnabledForNewUserNamespaceRepositories())
                .dependabotAlertsEnabledForNewRepositories(from.dependabotAlertsEnabledForNewRepositories())
                .secretScanningEnabledForNewRepositories(from.secretScanningEnabledForNewRepositories())
                .secretScanningPushProtectionEnabledForNewRepositories(from.secretScanningPushProtectionEnabledForNewRepositories())
                .secretScanningPushProtectionCustomLink(from.secretScanningPushProtectionCustomLink())
                .secretScanningNonProviderPatternsEnabledForNewRepositories(from.secretScanningNonProviderPatternsEnabledForNewRepositories())
                .secretScanningValidityChecksEnabled(from.secretScanningValidityChecksEnabled());
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder advancedSecurityEnabledForNewRepositories(final boolean advancedSecurityEnabledForNewRepositories) {
        this.advancedSecurityEnabledForNewRepositories = advancedSecurityEnabledForNewRepositories;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder advancedSecurityEnabledForNewUserNamespaceRepositories(final Boolean advancedSecurityEnabledForNewUserNamespaceRepositories) {
        this.advancedSecurityEnabledForNewUserNamespaceRepositories = advancedSecurityEnabledForNewUserNamespaceRepositories;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder dependabotAlertsEnabledForNewRepositories(final boolean dependabotAlertsEnabledForNewRepositories) {
        this.dependabotAlertsEnabledForNewRepositories = dependabotAlertsEnabledForNewRepositories;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder secretScanningEnabledForNewRepositories(final boolean secretScanningEnabledForNewRepositories) {
        this.secretScanningEnabledForNewRepositories = secretScanningEnabledForNewRepositories;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder secretScanningPushProtectionEnabledForNewRepositories(final boolean secretScanningPushProtectionEnabledForNewRepositories) {
        this.secretScanningPushProtectionEnabledForNewRepositories = secretScanningPushProtectionEnabledForNewRepositories;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder secretScanningPushProtectionCustomLink(final String secretScanningPushProtectionCustomLink) {
        this.secretScanningPushProtectionCustomLink = secretScanningPushProtectionCustomLink;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder secretScanningNonProviderPatternsEnabledForNewRepositories(final Boolean secretScanningNonProviderPatternsEnabledForNewRepositories) {
        this.secretScanningNonProviderPatternsEnabledForNewRepositories = secretScanningNonProviderPatternsEnabledForNewRepositories;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettingsBuilder secretScanningValidityChecksEnabled(final Boolean secretScanningValidityChecksEnabled) {
        this.secretScanningValidityChecksEnabled = secretScanningValidityChecksEnabled;
        return this;
    }

    public GitHubEnterpriseSecurityAnalysisSettings build() {
        return new GitHubEnterpriseSecurityAnalysisSettings(advancedSecurityEnabledForNewRepositories, advancedSecurityEnabledForNewUserNamespaceRepositories, dependabotAlertsEnabledForNewRepositories, secretScanningEnabledForNewRepositories, secretScanningPushProtectionEnabledForNewRepositories, secretScanningPushProtectionCustomLink, secretScanningNonProviderPatternsEnabledForNewRepositories, secretScanningValidityChecksEnabled);
    }
}
