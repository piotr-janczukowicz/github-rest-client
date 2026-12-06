package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecretScanningDelegatedBypassOptions;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecurityAndAnalysisStatus;

@Generated
public final class GitHubUpdateRepositorySecurityAndAnalysisBuilder {

    private GitHubSecurityAndAnalysisStatus advancedSecurity;
    private GitHubSecurityAndAnalysisStatus codeSecurity;
    private GitHubSecurityAndAnalysisStatus secretScanning;
    private GitHubSecurityAndAnalysisStatus secretScanningPushProtection;
    private GitHubSecurityAndAnalysisStatus secretScanningAiDetection;
    private GitHubSecurityAndAnalysisStatus secretScanningNonProviderPatterns;
    private GitHubSecurityAndAnalysisStatus secretScanningDelegatedAlertDismissal;
    private GitHubSecurityAndAnalysisStatus secretScanningDelegatedBypass;
    private GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions;
    private GitHubSecurityAndAnalysisStatus secretScanningValidityChecks;

    private GitHubUpdateRepositorySecurityAndAnalysisBuilder() {}

    public static GitHubUpdateRepositorySecurityAndAnalysisBuilder builder() {
        return new GitHubUpdateRepositorySecurityAndAnalysisBuilder();
    }

    public static GitHubUpdateRepositorySecurityAndAnalysisBuilder builder(final GitHubUpdateRepositorySecurityAndAnalysis from) {
        return new GitHubUpdateRepositorySecurityAndAnalysisBuilder()
                .advancedSecurity(from.advancedSecurity())
                .codeSecurity(from.codeSecurity())
                .secretScanning(from.secretScanning())
                .secretScanningPushProtection(from.secretScanningPushProtection())
                .secretScanningAiDetection(from.secretScanningAiDetection())
                .secretScanningNonProviderPatterns(from.secretScanningNonProviderPatterns())
                .secretScanningDelegatedAlertDismissal(from.secretScanningDelegatedAlertDismissal())
                .secretScanningDelegatedBypass(from.secretScanningDelegatedBypass())
                .secretScanningDelegatedBypassOptions(from.secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(from.secretScanningValidityChecks());
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder advancedSecurity(final GitHubSecurityAndAnalysisStatus advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder codeSecurity(final GitHubSecurityAndAnalysisStatus codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanning(final GitHubSecurityAndAnalysisStatus secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningPushProtection(final GitHubSecurityAndAnalysisStatus secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningAiDetection(final GitHubSecurityAndAnalysisStatus secretScanningAiDetection) {
        this.secretScanningAiDetection = secretScanningAiDetection;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningNonProviderPatterns(final GitHubSecurityAndAnalysisStatus secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningDelegatedAlertDismissal(final GitHubSecurityAndAnalysisStatus secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningDelegatedBypass(final GitHubSecurityAndAnalysisStatus secretScanningDelegatedBypass) {
        this.secretScanningDelegatedBypass = secretScanningDelegatedBypass;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningDelegatedBypassOptions(final GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions) {
        this.secretScanningDelegatedBypassOptions = secretScanningDelegatedBypassOptions;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysisBuilder secretScanningValidityChecks(final GitHubSecurityAndAnalysisStatus secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubUpdateRepositorySecurityAndAnalysis build() {
        return new GitHubUpdateRepositorySecurityAndAnalysis(advancedSecurity, codeSecurity, secretScanning, secretScanningPushProtection, secretScanningAiDetection, secretScanningNonProviderPatterns, secretScanningDelegatedAlertDismissal, secretScanningDelegatedBypass, secretScanningDelegatedBypassOptions, secretScanningValidityChecks);
    }
}
