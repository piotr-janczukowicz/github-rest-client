package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodeSecurityConfigurationBuilder {

    private Long id;
    private String name;
    private GitHubCodeSecurityTargetType targetType;
    private String description;
    private GitHubCodeSecurityAdvancedSecurity advancedSecurity;
    private GitHubCodeSecurityEnablement dependencyGraph;
    private GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction;
    private GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions;
    private GitHubCodeSecurityEnablement dependabotAlerts;
    private GitHubCodeSecurityEnablement dependabotReachability;
    private GitHubCodeSecurityEnablement dependabotSecurityUpdates;
    private GitHubCodeSecurityEnablement dependabotDelegatedAlertDismissal;
    private GitHubCodeSecurityConfigurationCodeScanningOptions codeScanningOptions;
    private GitHubCodeSecurityEnablement codeScanningDefaultSetup;
    private GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions codeScanningDefaultSetupOptions;
    private GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal;
    private GitHubCodeSecurityEnablement secretScanning;
    private GitHubCodeSecurityEnablement secretScanningPushProtection;
    private GitHubCodeSecurityEnablement secretScanningDelegatedBypass;
    private GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions;
    private GitHubCodeSecurityEnablement secretScanningValidityChecks;
    private GitHubCodeSecurityEnablement secretScanningNonProviderPatterns;
    private GitHubCodeSecurityEnablement secretScanningGenericSecrets;
    private GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection;
    private GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal;
    private GitHubCodeSecurityEnablement secretScanningExtendedMetadata;
    private GitHubCodeSecurityEnablement privateVulnerabilityReporting;
    private GitHubCodeSecurityEnforcement enforcement;
    private String url;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubCodeSecurityConfigurationBuilder() {}

    public static GitHubCodeSecurityConfigurationBuilder builder() {
        return new GitHubCodeSecurityConfigurationBuilder();
    }

    public static GitHubCodeSecurityConfigurationBuilder builder(final GitHubCodeSecurityConfiguration from) {
        return new GitHubCodeSecurityConfigurationBuilder()
                .id(from.id())
                .name(from.name())
                .targetType(from.targetType())
                .description(from.description())
                .advancedSecurity(from.advancedSecurity())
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
                .enforcement(from.enforcement())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubCodeSecurityConfigurationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder targetType(final GitHubCodeSecurityTargetType targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder advancedSecurity(final GitHubCodeSecurityAdvancedSecurity advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependencyGraph(final GitHubCodeSecurityEnablement dependencyGraph) {
        this.dependencyGraph = dependencyGraph;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependencyGraphAutosubmitAction(final GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction) {
        this.dependencyGraphAutosubmitAction = dependencyGraphAutosubmitAction;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependencyGraphAutosubmitActionOptions(final GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions) {
        this.dependencyGraphAutosubmitActionOptions = dependencyGraphAutosubmitActionOptions;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependabotAlerts(final GitHubCodeSecurityEnablement dependabotAlerts) {
        this.dependabotAlerts = dependabotAlerts;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependabotReachability(final GitHubCodeSecurityEnablement dependabotReachability) {
        this.dependabotReachability = dependabotReachability;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependabotSecurityUpdates(final GitHubCodeSecurityEnablement dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder dependabotDelegatedAlertDismissal(final GitHubCodeSecurityEnablement dependabotDelegatedAlertDismissal) {
        this.dependabotDelegatedAlertDismissal = dependabotDelegatedAlertDismissal;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder codeScanningOptions(final GitHubCodeSecurityConfigurationCodeScanningOptions codeScanningOptions) {
        this.codeScanningOptions = codeScanningOptions;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder codeScanningDefaultSetup(final GitHubCodeSecurityEnablement codeScanningDefaultSetup) {
        this.codeScanningDefaultSetup = codeScanningDefaultSetup;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder codeScanningDefaultSetupOptions(final GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions codeScanningDefaultSetupOptions) {
        this.codeScanningDefaultSetupOptions = codeScanningDefaultSetupOptions;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder codeScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal) {
        this.codeScanningDelegatedAlertDismissal = codeScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanning(final GitHubCodeSecurityEnablement secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningPushProtection(final GitHubCodeSecurityEnablement secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningDelegatedBypass(final GitHubCodeSecurityEnablement secretScanningDelegatedBypass) {
        this.secretScanningDelegatedBypass = secretScanningDelegatedBypass;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningDelegatedBypassOptions(final GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions) {
        this.secretScanningDelegatedBypassOptions = secretScanningDelegatedBypassOptions;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningValidityChecks(final GitHubCodeSecurityEnablement secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningNonProviderPatterns(final GitHubCodeSecurityEnablement secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningGenericSecrets(final GitHubCodeSecurityEnablement secretScanningGenericSecrets) {
        this.secretScanningGenericSecrets = secretScanningGenericSecrets;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningGenericSecretsPushProtection(final GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection) {
        this.secretScanningGenericSecretsPushProtection = secretScanningGenericSecretsPushProtection;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningDelegatedAlertDismissal(final GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder secretScanningExtendedMetadata(final GitHubCodeSecurityEnablement secretScanningExtendedMetadata) {
        this.secretScanningExtendedMetadata = secretScanningExtendedMetadata;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder privateVulnerabilityReporting(final GitHubCodeSecurityEnablement privateVulnerabilityReporting) {
        this.privateVulnerabilityReporting = privateVulnerabilityReporting;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder enforcement(final GitHubCodeSecurityEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeSecurityConfigurationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeSecurityConfiguration build() {
        return new GitHubCodeSecurityConfiguration(id, name, targetType, description, advancedSecurity, dependencyGraph, dependencyGraphAutosubmitAction, dependencyGraphAutosubmitActionOptions, dependabotAlerts, dependabotReachability, dependabotSecurityUpdates, dependabotDelegatedAlertDismissal, codeScanningOptions, codeScanningDefaultSetup, codeScanningDefaultSetupOptions, codeScanningDelegatedAlertDismissal, secretScanning, secretScanningPushProtection, secretScanningDelegatedBypass, secretScanningDelegatedBypassOptions, secretScanningValidityChecks, secretScanningNonProviderPatterns, secretScanningGenericSecrets, secretScanningGenericSecretsPushProtection, secretScanningDelegatedAlertDismissal, secretScanningExtendedMetadata, privateVulnerabilityReporting, enforcement, url, htmlUrl, createdAt, updatedAt);
    }
}
