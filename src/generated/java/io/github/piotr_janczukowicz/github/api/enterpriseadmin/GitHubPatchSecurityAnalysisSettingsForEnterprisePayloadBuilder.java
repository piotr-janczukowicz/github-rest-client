package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder {

    private Boolean advancedSecurityEnabledForNewRepositories;
    private Boolean advancedSecurityEnabledNewUserNamespaceRepos;
    private Boolean dependabotAlertsEnabledForNewRepositories;
    private Boolean secretScanningEnabledForNewRepositories;
    private Boolean secretScanningPushProtectionEnabledForNewRepositories;
    private OptionalNull<String> secretScanningPushProtectionCustomLink;
    private OptionalNull<Boolean> secretScanningNonProviderPatternsEnabledForNewRepositories;

    private GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder() {}

    public static GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder builder() {
        return new GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder();
    }

    public static GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder builder(final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload from) {
        return new GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder()
                .advancedSecurityEnabledForNewRepositories(from.advancedSecurityEnabledForNewRepositories())
                .advancedSecurityEnabledNewUserNamespaceRepos(from.advancedSecurityEnabledNewUserNamespaceRepos())
                .dependabotAlertsEnabledForNewRepositories(from.dependabotAlertsEnabledForNewRepositories())
                .secretScanningEnabledForNewRepositories(from.secretScanningEnabledForNewRepositories())
                .secretScanningPushProtectionEnabledForNewRepositories(from.secretScanningPushProtectionEnabledForNewRepositories())
                .secretScanningPushProtectionCustomLink(from.secretScanningPushProtectionCustomLink())
                .secretScanningNonProviderPatternsEnabledForNewRepositories(from.secretScanningNonProviderPatternsEnabledForNewRepositories());
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder advancedSecurityEnabledForNewRepositories(final Boolean advancedSecurityEnabledForNewRepositories) {
        this.advancedSecurityEnabledForNewRepositories = advancedSecurityEnabledForNewRepositories;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder advancedSecurityEnabledNewUserNamespaceRepos(final Boolean advancedSecurityEnabledNewUserNamespaceRepos) {
        this.advancedSecurityEnabledNewUserNamespaceRepos = advancedSecurityEnabledNewUserNamespaceRepos;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder dependabotAlertsEnabledForNewRepositories(final Boolean dependabotAlertsEnabledForNewRepositories) {
        this.dependabotAlertsEnabledForNewRepositories = dependabotAlertsEnabledForNewRepositories;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder secretScanningEnabledForNewRepositories(final Boolean secretScanningEnabledForNewRepositories) {
        this.secretScanningEnabledForNewRepositories = secretScanningEnabledForNewRepositories;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder secretScanningPushProtectionEnabledForNewRepositories(final Boolean secretScanningPushProtectionEnabledForNewRepositories) {
        this.secretScanningPushProtectionEnabledForNewRepositories = secretScanningPushProtectionEnabledForNewRepositories;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder secretScanningPushProtectionCustomLink(final OptionalNull<String> secretScanningPushProtectionCustomLink) {
        this.secretScanningPushProtectionCustomLink = secretScanningPushProtectionCustomLink;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayloadBuilder secretScanningNonProviderPatternsEnabledForNewRepositories(final OptionalNull<Boolean> secretScanningNonProviderPatternsEnabledForNewRepositories) {
        this.secretScanningNonProviderPatternsEnabledForNewRepositories = secretScanningNonProviderPatternsEnabledForNewRepositories;
        return this;
    }

    public GitHubPatchSecurityAnalysisSettingsForEnterprisePayload build() {
        return new GitHubPatchSecurityAnalysisSettingsForEnterprisePayload(advancedSecurityEnabledForNewRepositories, advancedSecurityEnabledNewUserNamespaceRepos, dependabotAlertsEnabledForNewRepositories, secretScanningEnabledForNewRepositories, secretScanningPushProtectionEnabledForNewRepositories, secretScanningPushProtectionCustomLink, secretScanningNonProviderPatternsEnabledForNewRepositories);
    }
}
