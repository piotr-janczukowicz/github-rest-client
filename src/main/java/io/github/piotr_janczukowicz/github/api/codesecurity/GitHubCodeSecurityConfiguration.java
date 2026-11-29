package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeSecurityConfiguration(
        @Nullable Long id,
        @Nullable String name,
        @Nullable GitHubCodeSecurityTargetType targetType,
        @Nullable String description,
        @Nullable GitHubCodeSecurityAdvancedSecurity advancedSecurity,
        @Nullable GitHubCodeSecurityEnablement dependencyGraph,
        @Nullable GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction,
        @Nullable GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions,
        @Nullable GitHubCodeSecurityEnablement dependabotAlerts,
        @Nullable GitHubCodeSecurityEnablement dependabotReachability,
        @Nullable GitHubCodeSecurityEnablement dependabotSecurityUpdates,
        @Nullable GitHubCodeSecurityEnablement dependabotDelegatedAlertDismissal,
        @Nullable GitHubCodeSecurityConfigurationCodeScanningOptions codeScanningOptions,
        @Nullable GitHubCodeSecurityEnablement codeScanningDefaultSetup,
        @Nullable GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions codeScanningDefaultSetupOptions,
        @Nullable GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal,
        @Nullable GitHubCodeSecurityEnablement secretScanning,
        @Nullable GitHubCodeSecurityEnablement secretScanningPushProtection,
        @Nullable GitHubCodeSecurityEnablement secretScanningDelegatedBypass,
        @Nullable GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions,
        @Nullable GitHubCodeSecurityEnablement secretScanningValidityChecks,
        @Nullable GitHubCodeSecurityEnablement secretScanningNonProviderPatterns,
        @Nullable GitHubCodeSecurityEnablement secretScanningGenericSecrets,
        @Nullable GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection,
        @Nullable GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal,
        @Nullable GitHubCodeSecurityEnablement secretScanningExtendedMetadata,
        @Nullable GitHubCodeSecurityEnablement privateVulnerabilityReporting,
        @Nullable GitHubCodeSecurityEnforcement enforcement,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
