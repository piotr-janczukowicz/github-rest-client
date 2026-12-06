package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateConfigurationPayloadBuilder {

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
    private GitHubCodeSecurityEnablement codeScanningDefaultSetup;
    private OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions;
    private OptionalNull<GitHubCodeScanningOptions> codeScanningOptions;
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

    private GitHubUpdateConfigurationPayloadBuilder() {}

    public static GitHubUpdateConfigurationPayloadBuilder builder() {
        return new GitHubUpdateConfigurationPayloadBuilder();
    }

    public static GitHubUpdateConfigurationPayloadBuilder builder(final GitHubUpdateConfigurationPayload from) {
        return new GitHubUpdateConfigurationPayloadBuilder()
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
                .codeScanningDefaultSetup(from.codeScanningDefaultSetup())
                .codeScanningDefaultSetupOptions(from.codeScanningDefaultSetupOptions())
                .codeScanningOptions(from.codeScanningOptions())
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

    public GitHubUpdateConfigurationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder advancedSecurity(final GitHubCodeSecurityAdvancedSecurity advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder codeSecurity(final GitHubCodeSecurityEnablement codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependencyGraph(final GitHubCodeSecurityEnablement dependencyGraph) {
        this.dependencyGraph = dependencyGraph;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependencyGraphAutosubmitAction(final GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction) {
        this.dependencyGraphAutosubmitAction = dependencyGraphAutosubmitAction;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependencyGraphAutosubmitActionOptions(final GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions) {
        this.dependencyGraphAutosubmitActionOptions = dependencyGraphAutosubmitActionOptions;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependabotAlerts(final GitHubCodeSecurityEnablement dependabotAlerts) {
        this.dependabotAlerts = dependabotAlerts;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependabotReachability(final GitHubCodeSecurityEnablement dependabotReachability) {
        this.dependabotReachability = dependabotReachability;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependabotSecurityUpdates(final GitHubCodeSecurityEnablement dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder dependabotDelegatedAlertDismissal(final GitHubCodeSecurityEnablement dependabotDelegatedAlertDismissal) {
        this.dependabotDelegatedAlertDismissal = dependabotDelegatedAlertDismissal;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder codeScanningDefaultSetup(final GitHubCodeSecurityEnablement codeScanningDefaultSetup) {
        this.codeScanningDefaultSetup = codeScanningDefaultSetup;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder codeScanningDefaultSetupOptions(final OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions) {
        this.codeScanningDefaultSetupOptions = codeScanningDefaultSetupOptions;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder codeScanningOptions(final OptionalNull<GitHubCodeScanningOptions> codeScanningOptions) {
        this.codeScanningOptions = codeScanningOptions;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder codeScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal) {
        this.codeScanningDelegatedAlertDismissal = codeScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretProtection(final GitHubCodeSecurityEnablement secretProtection) {
        this.secretProtection = secretProtection;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanning(final GitHubCodeSecurityEnablement secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningPushProtection(final GitHubCodeSecurityEnablement secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningDelegatedBypass(final GitHubCodeSecurityEnablement secretScanningDelegatedBypass) {
        this.secretScanningDelegatedBypass = secretScanningDelegatedBypass;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningDelegatedBypassOptions(final GitHubSecretScanningDelegatedBypassOptionsInput secretScanningDelegatedBypassOptions) {
        this.secretScanningDelegatedBypassOptions = secretScanningDelegatedBypassOptions;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningValidityChecks(final GitHubCodeSecurityEnablement secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningNonProviderPatterns(final GitHubCodeSecurityEnablement secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningGenericSecrets(final GitHubCodeSecurityEnablement secretScanningGenericSecrets) {
        this.secretScanningGenericSecrets = secretScanningGenericSecrets;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningGenericSecretsPushProtection(final GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection) {
        this.secretScanningGenericSecretsPushProtection = secretScanningGenericSecretsPushProtection;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder secretScanningExtendedMetadata(final GitHubCodeSecurityEnablement secretScanningExtendedMetadata) {
        this.secretScanningExtendedMetadata = secretScanningExtendedMetadata;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder privateVulnerabilityReporting(final GitHubCodeSecurityEnablement privateVulnerabilityReporting) {
        this.privateVulnerabilityReporting = privateVulnerabilityReporting;
        return this;
    }

    public GitHubUpdateConfigurationPayloadBuilder enforcement(final GitHubCodeSecurityOrgEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdateConfigurationPayload build() {
        return new GitHubUpdateConfigurationPayload(name, description, advancedSecurity, codeSecurity, dependencyGraph, dependencyGraphAutosubmitAction, dependencyGraphAutosubmitActionOptions, dependabotAlerts, dependabotReachability, dependabotSecurityUpdates, dependabotDelegatedAlertDismissal, codeScanningDefaultSetup, codeScanningDefaultSetupOptions, codeScanningOptions, codeScanningDelegatedAlertDismissal, secretProtection, secretScanning, secretScanningPushProtection, secretScanningDelegatedBypass, secretScanningDelegatedBypassOptions, secretScanningValidityChecks, secretScanningNonProviderPatterns, secretScanningGenericSecrets, secretScanningGenericSecretsPushProtection, secretScanningDelegatedAlertDismissal, secretScanningExtendedMetadata, privateVulnerabilityReporting, enforcement);
    }
}
