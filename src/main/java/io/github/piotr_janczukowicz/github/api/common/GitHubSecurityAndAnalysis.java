package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSecurityAndAnalysis(
        @Nullable GitHubSecurityAndAnalysisStatus advancedSecurity,
        @Nullable GitHubSecurityAndAnalysisStatus codeSecurity,
        @Nullable GitHubSecurityAndAnalysisStatus dependabotSecurityUpdates,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanning,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningPushProtection,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningNonProviderPatterns,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningAiDetection,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningDelegatedAlertDismissal,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningDelegatedBypass,
        @Nullable GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningValidityChecks) {}
