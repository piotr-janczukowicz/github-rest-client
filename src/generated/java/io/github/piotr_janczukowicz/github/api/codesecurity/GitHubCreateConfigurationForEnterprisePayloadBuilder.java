package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateConfigurationForEnterprisePayloadBuilder {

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
    private OptionalNull<GitHubCodeScanningOptions> codeScanningOptions;
    private GitHubCodeSecurityEnablement codeScanningDefaultSetup;
    private OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions;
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

    private GitHubCreateConfigurationForEnterprisePayloadBuilder() {}

    public static GitHubCreateConfigurationForEnterprisePayloadBuilder builder() {
        return new GitHubCreateConfigurationForEnterprisePayloadBuilder();
    }

    public static GitHubCreateConfigurationForEnterprisePayloadBuilder builder(final GitHubCreateConfigurationForEnterprisePayload from) {
        return new GitHubCreateConfigurationForEnterprisePayloadBuilder()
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
                .codeScanningOptions(from.codeScanningOptions())
                .codeScanningDefaultSetup(from.codeScanningDefaultSetup())
                .codeScanningDefaultSetupOptions(from.codeScanningDefaultSetupOptions())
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

    public GitHubCreateConfigurationForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder advancedSecurity(final GitHubCodeSecurityAdvancedSecurity advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder codeSecurity(final GitHubCodeSecurityEnablement codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder dependencyGraph(final GitHubCodeSecurityEnablement dependencyGraph) {
        this.dependencyGraph = dependencyGraph;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder dependencyGraphAutosubmitAction(final GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction) {
        this.dependencyGraphAutosubmitAction = dependencyGraphAutosubmitAction;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder dependencyGraphAutosubmitActionOptions(final GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions) {
        this.dependencyGraphAutosubmitActionOptions = dependencyGraphAutosubmitActionOptions;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder dependabotAlerts(final GitHubCodeSecurityEnablement dependabotAlerts) {
        this.dependabotAlerts = dependabotAlerts;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder dependabotReachability(final GitHubCodeSecurityEnablement dependabotReachability) {
        this.dependabotReachability = dependabotReachability;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder dependabotSecurityUpdates(final GitHubCodeSecurityEnablement dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder codeScanningOptions(final OptionalNull<GitHubCodeScanningOptions> codeScanningOptions) {
        this.codeScanningOptions = codeScanningOptions;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder codeScanningDefaultSetup(final GitHubCodeSecurityEnablement codeScanningDefaultSetup) {
        this.codeScanningDefaultSetup = codeScanningDefaultSetup;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder codeScanningDefaultSetupOptions(final OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions) {
        this.codeScanningDefaultSetupOptions = codeScanningDefaultSetupOptions;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder codeScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal) {
        this.codeScanningDelegatedAlertDismissal = codeScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretProtection(final GitHubCodeSecurityEnablement secretProtection) {
        this.secretProtection = secretProtection;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanning(final GitHubCodeSecurityEnablement secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningPushProtection(final GitHubCodeSecurityEnablement secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningValidityChecks(final GitHubCodeSecurityEnablement secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningNonProviderPatterns(final GitHubCodeSecurityEnablement secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningGenericSecrets(final GitHubCodeSecurityEnablement secretScanningGenericSecrets) {
        this.secretScanningGenericSecrets = secretScanningGenericSecrets;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningGenericSecretsPushProtection(final GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection) {
        this.secretScanningGenericSecretsPushProtection = secretScanningGenericSecretsPushProtection;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder secretScanningExtendedMetadata(final GitHubCodeSecurityEnablement secretScanningExtendedMetadata) {
        this.secretScanningExtendedMetadata = secretScanningExtendedMetadata;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder privateVulnerabilityReporting(final GitHubCodeSecurityEnablement privateVulnerabilityReporting) {
        this.privateVulnerabilityReporting = privateVulnerabilityReporting;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayloadBuilder enforcement(final GitHubCodeSecurityEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateConfigurationForEnterprisePayload build() {
        return new GitHubCreateConfigurationForEnterprisePayload(name, description, advancedSecurity, codeSecurity, dependencyGraph, dependencyGraphAutosubmitAction, dependencyGraphAutosubmitActionOptions, dependabotAlerts, dependabotReachability, dependabotSecurityUpdates, codeScanningOptions, codeScanningDefaultSetup, codeScanningDefaultSetupOptions, codeScanningDelegatedAlertDismissal, secretProtection, secretScanning, secretScanningPushProtection, secretScanningValidityChecks, secretScanningNonProviderPatterns, secretScanningGenericSecrets, secretScanningGenericSecretsPushProtection, secretScanningDelegatedAlertDismissal, secretScanningExtendedMetadata, privateVulnerabilityReporting, enforcement);
    }
}
