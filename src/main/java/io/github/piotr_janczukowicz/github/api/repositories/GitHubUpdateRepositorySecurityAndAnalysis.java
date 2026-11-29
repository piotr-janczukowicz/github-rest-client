package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecretScanningDelegatedBypassOptions;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecurityAndAnalysisStatus;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateRepositorySecurityAndAnalysis(
        @Nullable GitHubSecurityAndAnalysisStatus advancedSecurity,
        @Nullable GitHubSecurityAndAnalysisStatus codeSecurity,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanning,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningPushProtection,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningAiDetection,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningNonProviderPatterns,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningDelegatedAlertDismissal,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningDelegatedBypass,
        @Nullable GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions,
        @Nullable GitHubSecurityAndAnalysisStatus secretScanningValidityChecks) {}
