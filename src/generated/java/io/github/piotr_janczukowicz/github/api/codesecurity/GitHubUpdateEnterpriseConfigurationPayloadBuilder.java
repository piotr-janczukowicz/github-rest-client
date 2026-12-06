package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateEnterpriseConfigurationPayloadBuilder {

    private String name;
    private String description;
    private GitHubCodeSecurityAdvancedSecurity advancedSecurity;
    private GitHubCodeSecurityEnablement codeSecurity;
    private GitHubCodeSecurityEnablement dependencyGraph;
    private GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction;
    private GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions;
    private GitHubCodeSecurityEnablement dependabotAlerts;
    private GitHubCodeSecurityEnablement dependabotReachability;
    private GitHubCodeSecurityEnablement dependabotSecurityUpdates;
    private GitHubCodeSecurityEnablement codeScanningDefaultSetup;
    private OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions;
    private OptionalNull<GitHubCodeScanningOptions> codeScanningOptions;
    private GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal;
    private GitHubCodeSecurityEnablement secretProtection;
    private GitHubCodeSecurityEnablement secretScanning;
    private GitHubCodeSecurityEnablement secretScanningPushProtection;
    private GitHubCodeSecurityEnablement secretScanningValidityChecks;
    private GitHubCodeSecurityEnablement secretScanningNonProviderPatterns;
    private GitHubCodeSecurityEnablement secretScanningGenericSecrets;
    private GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection;
    private GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal;
    private GitHubCodeSecurityEnablement secretScanningExtendedMetadata;
    private GitHubCodeSecurityEnablement privateVulnerabilityReporting;
    private GitHubCodeSecurityEnforcement enforcement;

    private GitHubUpdateEnterpriseConfigurationPayloadBuilder() {}

    public static GitHubUpdateEnterpriseConfigurationPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseConfigurationPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseConfigurationPayloadBuilder builder(final GitHubUpdateEnterpriseConfigurationPayload from) {
        return new GitHubUpdateEnterpriseConfigurationPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .advancedSecurity(from.advancedSecurity())
                .codeSecurity(from.codeSecurity())
                .dependencyGraph(from.dependencyGraph())
                .dependencyGraphAutosubmitAction(from.dependencyGraphAutosubmitAction())
                .dependencyGraphAutosubmitActionOptions(from.dependencyGraphAutosubmitActionOptions())
                .dependabotAlerts(from.dependabotAlerts())
                .dependabotReachability(from.dependabotReachability())
                .dependabotSecurityUpdates(from.dependabotSecurityUpdates())
                .codeScanningDefaultSetup(from.codeScanningDefaultSetup())
                .codeScanningDefaultSetupOptions(from.codeScanningDefaultSetupOptions())
                .codeScanningOptions(from.codeScanningOptions())
                .codeScanningDelegatedAlertDismissal(from.codeScanningDelegatedAlertDismissal())
                .secretProtection(from.secretProtection())
                .secretScanning(from.secretScanning())
                .secretScanningPushProtection(from.secretScanningPushProtection())
                .secretScanningValidityChecks(from.secretScanningValidityChecks())
                .secretScanningNonProviderPatterns(from.secretScanningNonProviderPatterns())
                .secretScanningGenericSecrets(from.secretScanningGenericSecrets())
                .secretScanningGenericSecretsPushProtection(from.secretScanningGenericSecretsPushProtection())
                .secretScanningDelegatedAlertDismissal(from.secretScanningDelegatedAlertDismissal())
                .secretScanningExtendedMetadata(from.secretScanningExtendedMetadata())
                .privateVulnerabilityReporting(from.privateVulnerabilityReporting())
                .enforcement(from.enforcement());
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder advancedSecurity(final GitHubCodeSecurityAdvancedSecurity advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder codeSecurity(final GitHubCodeSecurityEnablement codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder dependencyGraph(final GitHubCodeSecurityEnablement dependencyGraph) {
        this.dependencyGraph = dependencyGraph;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder dependencyGraphAutosubmitAction(final GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction) {
        this.dependencyGraphAutosubmitAction = dependencyGraphAutosubmitAction;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder dependencyGraphAutosubmitActionOptions(final GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions) {
        this.dependencyGraphAutosubmitActionOptions = dependencyGraphAutosubmitActionOptions;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder dependabotAlerts(final GitHubCodeSecurityEnablement dependabotAlerts) {
        this.dependabotAlerts = dependabotAlerts;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder dependabotReachability(final GitHubCodeSecurityEnablement dependabotReachability) {
        this.dependabotReachability = dependabotReachability;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder dependabotSecurityUpdates(final GitHubCodeSecurityEnablement dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder codeScanningDefaultSetup(final GitHubCodeSecurityEnablement codeScanningDefaultSetup) {
        this.codeScanningDefaultSetup = codeScanningDefaultSetup;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder codeScanningDefaultSetupOptions(final OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions) {
        this.codeScanningDefaultSetupOptions = codeScanningDefaultSetupOptions;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder codeScanningOptions(final OptionalNull<GitHubCodeScanningOptions> codeScanningOptions) {
        this.codeScanningOptions = codeScanningOptions;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder codeScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal) {
        this.codeScanningDelegatedAlertDismissal = codeScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretProtection(final GitHubCodeSecurityEnablement secretProtection) {
        this.secretProtection = secretProtection;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanning(final GitHubCodeSecurityEnablement secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningPushProtection(final GitHubCodeSecurityEnablement secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningValidityChecks(final GitHubCodeSecurityEnablement secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningNonProviderPatterns(final GitHubCodeSecurityEnablement secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningGenericSecrets(final GitHubCodeSecurityEnablement secretScanningGenericSecrets) {
        this.secretScanningGenericSecrets = secretScanningGenericSecrets;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningGenericSecretsPushProtection(final GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection) {
        this.secretScanningGenericSecretsPushProtection = secretScanningGenericSecretsPushProtection;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder secretScanningExtendedMetadata(final GitHubCodeSecurityEnablement secretScanningExtendedMetadata) {
        this.secretScanningExtendedMetadata = secretScanningExtendedMetadata;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder privateVulnerabilityReporting(final GitHubCodeSecurityEnablement privateVulnerabilityReporting) {
        this.privateVulnerabilityReporting = privateVulnerabilityReporting;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayloadBuilder enforcement(final GitHubCodeSecurityEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateEnterpriseConfigurationPayload build() {
        return new GitHubUpdateEnterpriseConfigurationPayload(name, description, advancedSecurity, codeSecurity, dependencyGraph, dependencyGraphAutosubmitAction, dependencyGraphAutosubmitActionOptions, dependabotAlerts, dependabotReachability, dependabotSecurityUpdates, codeScanningDefaultSetup, codeScanningDefaultSetupOptions, codeScanningOptions, codeScanningDelegatedAlertDismissal, secretProtection, secretScanning, secretScanningPushProtection, secretScanningValidityChecks, secretScanningNonProviderPatterns, secretScanningGenericSecrets, secretScanningGenericSecretsPushProtection, secretScanningDelegatedAlertDismissal, secretScanningExtendedMetadata, privateVulnerabilityReporting, enforcement);
    }
}
