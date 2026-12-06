package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateConfigurationPayloadBuilder {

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
    private GitHubCodeSecurityEnablement dependabotDelegatedAlertDismissal;
    private OptionalNull<GitHubCodeScanningOptions> codeScanningOptions;
    private GitHubCodeSecurityEnablement codeScanningDefaultSetup;
    private OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions;
    private GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal;
    private GitHubCodeSecurityEnablement secretProtection;
    private GitHubCodeSecurityEnablement secretScanning;
    private GitHubCodeSecurityEnablement secretScanningPushProtection;
    private GitHubCodeSecurityEnablement secretScanningDelegatedBypass;
    private GitHubSecretScanningDelegatedBypassOptionsInput secretScanningDelegatedBypassOptions;
    private GitHubCodeSecurityEnablement secretScanningValidityChecks;
    private GitHubCodeSecurityEnablement secretScanningNonProviderPatterns;
    private GitHubCodeSecurityEnablement secretScanningGenericSecrets;
    private GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection;
    private GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal;
    private GitHubCodeSecurityEnablement secretScanningExtendedMetadata;
    private GitHubCodeSecurityEnablement privateVulnerabilityReporting;
    private GitHubCodeSecurityOrgEnforcement enforcement;

    private GitHubCreateConfigurationPayloadBuilder() {}

    public static GitHubCreateConfigurationPayloadBuilder builder() {
        return new GitHubCreateConfigurationPayloadBuilder();
    }

    public static GitHubCreateConfigurationPayloadBuilder builder(final GitHubCreateConfigurationPayload from) {
        return new GitHubCreateConfigurationPayloadBuilder()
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
                .dependabotDelegatedAlertDismissal(from.dependabotDelegatedAlertDismissal())
                .codeScanningOptions(from.codeScanningOptions())
                .codeScanningDefaultSetup(from.codeScanningDefaultSetup())
                .codeScanningDefaultSetupOptions(from.codeScanningDefaultSetupOptions())
                .codeScanningDelegatedAlertDismissal(from.codeScanningDelegatedAlertDismissal())
                .secretProtection(from.secretProtection())
                .secretScanning(from.secretScanning())
                .secretScanningPushProtection(from.secretScanningPushProtection())
                .secretScanningDelegatedBypass(from.secretScanningDelegatedBypass())
                .secretScanningDelegatedBypassOptions(from.secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(from.secretScanningValidityChecks())
                .secretScanningNonProviderPatterns(from.secretScanningNonProviderPatterns())
                .secretScanningGenericSecrets(from.secretScanningGenericSecrets())
                .secretScanningGenericSecretsPushProtection(from.secretScanningGenericSecretsPushProtection())
                .secretScanningDelegatedAlertDismissal(from.secretScanningDelegatedAlertDismissal())
                .secretScanningExtendedMetadata(from.secretScanningExtendedMetadata())
                .privateVulnerabilityReporting(from.privateVulnerabilityReporting())
                .enforcement(from.enforcement());
    }

    public GitHubCreateConfigurationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder advancedSecurity(final GitHubCodeSecurityAdvancedSecurity advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder codeSecurity(final GitHubCodeSecurityEnablement codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependencyGraph(final GitHubCodeSecurityEnablement dependencyGraph) {
        this.dependencyGraph = dependencyGraph;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependencyGraphAutosubmitAction(final GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction) {
        this.dependencyGraphAutosubmitAction = dependencyGraphAutosubmitAction;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependencyGraphAutosubmitActionOptions(final GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions) {
        this.dependencyGraphAutosubmitActionOptions = dependencyGraphAutosubmitActionOptions;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependabotAlerts(final GitHubCodeSecurityEnablement dependabotAlerts) {
        this.dependabotAlerts = dependabotAlerts;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependabotReachability(final GitHubCodeSecurityEnablement dependabotReachability) {
        this.dependabotReachability = dependabotReachability;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependabotSecurityUpdates(final GitHubCodeSecurityEnablement dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder dependabotDelegatedAlertDismissal(final GitHubCodeSecurityEnablement dependabotDelegatedAlertDismissal) {
        this.dependabotDelegatedAlertDismissal = dependabotDelegatedAlertDismissal;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder codeScanningOptions(final OptionalNull<GitHubCodeScanningOptions> codeScanningOptions) {
        this.codeScanningOptions = codeScanningOptions;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder codeScanningDefaultSetup(final GitHubCodeSecurityEnablement codeScanningDefaultSetup) {
        this.codeScanningDefaultSetup = codeScanningDefaultSetup;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder codeScanningDefaultSetupOptions(final OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions) {
        this.codeScanningDefaultSetupOptions = codeScanningDefaultSetupOptions;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder codeScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal) {
        this.codeScanningDelegatedAlertDismissal = codeScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretProtection(final GitHubCodeSecurityEnablement secretProtection) {
        this.secretProtection = secretProtection;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanning(final GitHubCodeSecurityEnablement secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningPushProtection(final GitHubCodeSecurityEnablement secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningDelegatedBypass(final GitHubCodeSecurityEnablement secretScanningDelegatedBypass) {
        this.secretScanningDelegatedBypass = secretScanningDelegatedBypass;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningDelegatedBypassOptions(final GitHubSecretScanningDelegatedBypassOptionsInput secretScanningDelegatedBypassOptions) {
        this.secretScanningDelegatedBypassOptions = secretScanningDelegatedBypassOptions;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningValidityChecks(final GitHubCodeSecurityEnablement secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningNonProviderPatterns(final GitHubCodeSecurityEnablement secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningGenericSecrets(final GitHubCodeSecurityEnablement secretScanningGenericSecrets) {
        this.secretScanningGenericSecrets = secretScanningGenericSecrets;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningGenericSecretsPushProtection(final GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection) {
        this.secretScanningGenericSecretsPushProtection = secretScanningGenericSecretsPushProtection;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder secretScanningExtendedMetadata(final GitHubCodeSecurityEnablement secretScanningExtendedMetadata) {
        this.secretScanningExtendedMetadata = secretScanningExtendedMetadata;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder privateVulnerabilityReporting(final GitHubCodeSecurityEnablement privateVulnerabilityReporting) {
        this.privateVulnerabilityReporting = privateVulnerabilityReporting;
        return this;
    }

    public GitHubCreateConfigurationPayloadBuilder enforcement(final GitHubCodeSecurityOrgEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreateConfigurationPayload build() {
        return new GitHubCreateConfigurationPayload(name, description, advancedSecurity, codeSecurity, dependencyGraph, dependencyGraphAutosubmitAction, dependencyGraphAutosubmitActionOptions, dependabotAlerts, dependabotReachability, dependabotSecurityUpdates, dependabotDelegatedAlertDismissal, codeScanningOptions, codeScanningDefaultSetup, codeScanningDefaultSetupOptions, codeScanningDelegatedAlertDismissal, secretProtection, secretScanning, secretScanningPushProtection, secretScanningDelegatedBypass, secretScanningDelegatedBypassOptions, secretScanningValidityChecks, secretScanningNonProviderPatterns, secretScanningGenericSecrets, secretScanningGenericSecretsPushProtection, secretScanningDelegatedAlertDismissal, secretScanningExtendedMetadata, privateVulnerabilityReporting, enforcement);
    }
}
