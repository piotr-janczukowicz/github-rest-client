package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecurityAndAnalysisBuilder {

    private GitHubSecurityAndAnalysisStatus advancedSecurity;
    private GitHubSecurityAndAnalysisStatus codeSecurity;
    private GitHubSecurityAndAnalysisStatus dependabotSecurityUpdates;
    private GitHubSecurityAndAnalysisStatus secretScanning;
    private GitHubSecurityAndAnalysisStatus secretScanningPushProtection;
    private GitHubSecurityAndAnalysisStatus secretScanningNonProviderPatterns;
    private GitHubSecurityAndAnalysisStatus secretScanningAiDetection;
    private GitHubSecurityAndAnalysisStatus secretScanningDelegatedAlertDismissal;
    private GitHubSecurityAndAnalysisStatus secretScanningDelegatedBypass;
    private GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions;
    private GitHubSecurityAndAnalysisStatus secretScanningValidityChecks;

    private GitHubSecurityAndAnalysisBuilder() {}

    public static GitHubSecurityAndAnalysisBuilder builder() {
        return new GitHubSecurityAndAnalysisBuilder();
    }

    public static GitHubSecurityAndAnalysisBuilder builder(final GitHubSecurityAndAnalysis from) {
        return new GitHubSecurityAndAnalysisBuilder()
                .advancedSecurity(from.advancedSecurity())
                .codeSecurity(from.codeSecurity())
                .dependabotSecurityUpdates(from.dependabotSecurityUpdates())
                .secretScanning(from.secretScanning())
                .secretScanningPushProtection(from.secretScanningPushProtection())
                .secretScanningNonProviderPatterns(from.secretScanningNonProviderPatterns())
                .secretScanningAiDetection(from.secretScanningAiDetection())
                .secretScanningDelegatedAlertDismissal(from.secretScanningDelegatedAlertDismissal())
                .secretScanningDelegatedBypass(from.secretScanningDelegatedBypass())
                .secretScanningDelegatedBypassOptions(from.secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(from.secretScanningValidityChecks());
    }

    public GitHubSecurityAndAnalysisBuilder advancedSecurity(final GitHubSecurityAndAnalysisStatus advancedSecurity) {
        this.advancedSecurity = advancedSecurity;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder codeSecurity(final GitHubSecurityAndAnalysisStatus codeSecurity) {
        this.codeSecurity = codeSecurity;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder dependabotSecurityUpdates(final GitHubSecurityAndAnalysisStatus dependabotSecurityUpdates) {
        this.dependabotSecurityUpdates = dependabotSecurityUpdates;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanning(final GitHubSecurityAndAnalysisStatus secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningPushProtection(final GitHubSecurityAndAnalysisStatus secretScanningPushProtection) {
        this.secretScanningPushProtection = secretScanningPushProtection;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningNonProviderPatterns(final GitHubSecurityAndAnalysisStatus secretScanningNonProviderPatterns) {
        this.secretScanningNonProviderPatterns = secretScanningNonProviderPatterns;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningAiDetection(final GitHubSecurityAndAnalysisStatus secretScanningAiDetection) {
        this.secretScanningAiDetection = secretScanningAiDetection;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningDelegatedAlertDismissal(final GitHubSecurityAndAnalysisStatus secretScanningDelegatedAlertDismissal) {
        this.secretScanningDelegatedAlertDismissal = secretScanningDelegatedAlertDismissal;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningDelegatedBypass(final GitHubSecurityAndAnalysisStatus secretScanningDelegatedBypass) {
        this.secretScanningDelegatedBypass = secretScanningDelegatedBypass;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningDelegatedBypassOptions(final GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions) {
        this.secretScanningDelegatedBypassOptions = secretScanningDelegatedBypassOptions;
        return this;
    }

    public GitHubSecurityAndAnalysisBuilder secretScanningValidityChecks(final GitHubSecurityAndAnalysisStatus secretScanningValidityChecks) {
        this.secretScanningValidityChecks = secretScanningValidityChecks;
        return this;
    }

    public GitHubSecurityAndAnalysis build() {
        return new GitHubSecurityAndAnalysis(advancedSecurity, codeSecurity, dependabotSecurityUpdates, secretScanning, secretScanningPushProtection, secretScanningNonProviderPatterns, secretScanningAiDetection, secretScanningDelegatedAlertDismissal, secretScanningDelegatedBypass, secretScanningDelegatedBypassOptions, secretScanningValidityChecks);
    }
}
