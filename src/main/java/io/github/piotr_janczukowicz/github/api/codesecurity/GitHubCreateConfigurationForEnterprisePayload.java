package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateConfigurationForEnterprisePayload(
        String name,
        @Nullable String description,
        @Nullable GitHubCodeSecurityAdvancedSecurity advancedSecurity,
        @Nullable GitHubCodeSecurityEnablement codeSecurity,
        @Nullable GitHubCodeSecurityEnablement dependencyGraph,
        @Nullable GitHubCodeSecurityEnablement dependencyGraphAutosubmitAction,
        @Nullable GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions,
        @Nullable GitHubCodeSecurityEnablement dependabotAlerts,
        @Nullable GitHubCodeSecurityEnablement dependabotReachability,
        @Nullable GitHubCodeSecurityEnablement dependabotSecurityUpdates,
        @Nullable OptionalNull<GitHubCodeScanningOptions> codeScanningOptions,
        @Nullable GitHubCodeSecurityEnablement codeScanningDefaultSetup,
        @Nullable OptionalNull<GitHubCodeScanningDefaultSetupOptions> codeScanningDefaultSetupOptions,
        @Nullable GitHubCodeSecurityEnablement codeScanningDelegatedAlertDismissal,
        @Nullable GitHubCodeSecurityEnablement secretProtection,
        @Nullable GitHubCodeSecurityEnablement secretScanning,
        @Nullable GitHubCodeSecurityEnablement secretScanningPushProtection,
        @Nullable GitHubCodeSecurityEnablement secretScanningValidityChecks,
        @Nullable GitHubCodeSecurityEnablement secretScanningNonProviderPatterns,
        @Nullable GitHubCodeSecurityEnablement secretScanningGenericSecrets,
        @Nullable GitHubCodeSecurityEnablement secretScanningGenericSecretsPushProtection,
        @Nullable GitHubCodeSecurityEnablement secretScanningDelegatedAlertDismissal,
        @Nullable GitHubCodeSecurityEnablement secretScanningExtendedMetadata,
        @Nullable GitHubCodeSecurityEnablement privateVulnerabilityReporting,
        @Nullable GitHubCodeSecurityEnforcement enforcement) {
    public GitHubCreateConfigurationForEnterprisePayload {
        requireNonNull(name, "name");
        requireMaxLength(description, 255, "description");
    }
}
