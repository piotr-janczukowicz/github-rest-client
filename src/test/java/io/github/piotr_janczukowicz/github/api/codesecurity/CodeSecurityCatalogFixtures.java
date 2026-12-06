package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class CodeSecurityCatalogFixtures {

    private CodeSecurityCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAttachConfigurationPayload attachConfigurationPayload() {
        return GitHubAttachConfigurationPayloadBuilder.builder()
                .scope(GitHubAttachConfigurationScope.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubAttachEnterpriseConfigurationPayload attachEnterpriseConfigurationPayload() {
        return GitHubAttachEnterpriseConfigurationPayloadBuilder.builder()
                .scope(GitHubAttachEnterpriseConfigurationScope.ALL)
                .build();
    }

    public static GitHubCodeScanningDefaultSetupOptions codeScanningDefaultSetupOptions() {
        return GitHubCodeScanningDefaultSetupOptionsBuilder.builder()
                .runnerType(GitHubCodeScanningRunnerType.STANDARD)
                .runnerLabel(OptionalNull.of("runner_label"))
                .build();
    }

    public static GitHubCodeScanningOptions codeScanningOptions() {
        return GitHubCodeScanningOptionsBuilder.builder()
                .allowAdvanced(OptionalNull.of(true))
                .build();
    }

    public static GitHubCodeSecurityConfiguration codeSecurityConfiguration() {
        return GitHubCodeSecurityConfigurationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .targetType(GitHubCodeSecurityTargetType.GLOBAL)
                .description("description")
                .advancedSecurity(GitHubCodeSecurityAdvancedSecurity.ENABLED)
                .dependencyGraph(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitAction(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitActionOptions(dependencyGraphAutosubmitActionOptions())
                .dependabotAlerts(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotReachability(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotSecurityUpdates(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningOptions(codeSecurityConfigurationCodeScanningOptions())
                .codeScanningDefaultSetup(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetupOptions(codeSecurityConfigurationCodeScanningDefaultSetupOptions())
                .codeScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanning(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedBypass(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedBypassOptions(secretScanningDelegatedBypassOptions())
                .secretScanningValidityChecks(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningNonProviderPatterns(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecrets(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecretsPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningExtendedMetadata(GitHubCodeSecurityEnablement.ENABLED)
                .privateVulnerabilityReporting(GitHubCodeSecurityEnablement.ENABLED)
                .enforcement(GitHubCodeSecurityEnforcement.ENFORCED)
                .url("url")
                .htmlUrl("html_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptions
            codeSecurityConfigurationCodeScanningDefaultSetupOptions() {
        return GitHubCodeSecurityConfigurationCodeScanningDefaultSetupOptionsBuilder.builder()
                .runnerType(GitHubCodeScanningRunnerType.STANDARD)
                .runnerLabel("runner_label")
                .build();
    }

    public static GitHubCodeSecurityConfigurationCodeScanningOptions codeSecurityConfigurationCodeScanningOptions() {
        return GitHubCodeSecurityConfigurationCodeScanningOptionsBuilder.builder()
                .allowAdvanced(true)
                .build();
    }

    public static GitHubCodeSecurityConfigurationForRepository codeSecurityConfigurationForRepository() {
        return GitHubCodeSecurityConfigurationForRepositoryBuilder.builder()
                .status(GitHubCodeSecurityAttachmentStatus.ATTACHED)
                .configuration(codeSecurityConfiguration())
                .build();
    }

    public static GitHubCodeSecurityConfigurationRepositories codeSecurityConfigurationRepositories() {
        return GitHubCodeSecurityConfigurationRepositoriesBuilder.builder()
                .status(GitHubCodeSecurityAttachmentStatus.ATTACHED)
                .repository(CommonCatalogFixtures.simpleRepository())
                .build();
    }

    public static GitHubCodeSecurityDefaultConfiguration codeSecurityDefaultConfiguration() {
        return GitHubCodeSecurityDefaultConfigurationBuilder.builder()
                .defaultForNewRepos(GitHubDefaultConfigurationForNewRepos.PUBLIC)
                .configuration(codeSecurityConfiguration())
                .build();
    }

    public static GitHubCreateConfigurationForEnterprisePayload createConfigurationForEnterprisePayload() {
        return GitHubCreateConfigurationForEnterprisePayloadBuilder.builder()
                .name("name")
                .description("description")
                .advancedSecurity(GitHubCodeSecurityAdvancedSecurity.ENABLED)
                .codeSecurity(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraph(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitAction(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitActionOptions(dependencyGraphAutosubmitActionOptions())
                .dependabotAlerts(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotReachability(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotSecurityUpdates(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningOptions(OptionalNull.of(codeScanningOptions()))
                .codeScanningDefaultSetup(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetupOptions(OptionalNull.of(codeScanningDefaultSetupOptions()))
                .codeScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanning(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningValidityChecks(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningNonProviderPatterns(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecrets(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecretsPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningExtendedMetadata(GitHubCodeSecurityEnablement.ENABLED)
                .privateVulnerabilityReporting(GitHubCodeSecurityEnablement.ENABLED)
                .enforcement(GitHubCodeSecurityEnforcement.ENFORCED)
                .build();
    }

    public static GitHubCreateConfigurationPayload createConfigurationPayload() {
        return GitHubCreateConfigurationPayloadBuilder.builder()
                .name("name")
                .description("description")
                .advancedSecurity(GitHubCodeSecurityAdvancedSecurity.ENABLED)
                .codeSecurity(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraph(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitAction(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitActionOptions(dependencyGraphAutosubmitActionOptions())
                .dependabotAlerts(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotReachability(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotSecurityUpdates(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningOptions(OptionalNull.of(codeScanningOptions()))
                .codeScanningDefaultSetup(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetupOptions(OptionalNull.of(codeScanningDefaultSetupOptions()))
                .codeScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanning(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedBypass(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedBypassOptions(secretScanningDelegatedBypassOptionsInput())
                .secretScanningValidityChecks(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningNonProviderPatterns(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecrets(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecretsPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningExtendedMetadata(GitHubCodeSecurityEnablement.ENABLED)
                .privateVulnerabilityReporting(GitHubCodeSecurityEnablement.ENABLED)
                .enforcement(GitHubCodeSecurityOrgEnforcement.ENFORCED)
                .build();
    }

    public static GitHubDependencyGraphAutosubmitActionOptions dependencyGraphAutosubmitActionOptions() {
        return GitHubDependencyGraphAutosubmitActionOptionsBuilder.builder()
                .labeledRunners(true)
                .build();
    }

    public static GitHubDetachConfigurationPayload detachConfigurationPayload() {
        return GitHubDetachConfigurationPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubGetConfigurationsForOrgFilter getConfigurationsForOrgFilter() {
        return GitHubGetConfigurationsForOrgFilterBuilder.builder()
                .targetType(GitHubGetConfigurationsForOrgTargetType.GLOBAL)
                .build();
    }

    public static GitHubGetRepositoriesForConfigurationFilter getRepositoriesForConfigurationFilter() {
        return GitHubGetRepositoriesForConfigurationFilterBuilder.builder()
                .status("status")
                .build();
    }

    public static GitHubGetRepositoriesForEnterpriseConfigurationFilter
            getRepositoriesForEnterpriseConfigurationFilter() {
        return GitHubGetRepositoriesForEnterpriseConfigurationFilterBuilder.builder()
                .status("status")
                .build();
    }

    public static GitHubSecretScanningDelegatedBypassOptions secretScanningDelegatedBypassOptions() {
        return GitHubSecretScanningDelegatedBypassOptionsBuilder.builder()
                .reviewers(List.of(secretScanningDelegatedBypassReviewer()))
                .build();
    }

    public static GitHubSecretScanningDelegatedBypassOptionsInput secretScanningDelegatedBypassOptionsInput() {
        return GitHubSecretScanningDelegatedBypassOptionsInputBuilder.builder()
                .reviewers(List.of(secretScanningDelegatedBypassReviewerInput()))
                .build();
    }

    public static GitHubSecretScanningDelegatedBypassReviewer secretScanningDelegatedBypassReviewer() {
        return GitHubSecretScanningDelegatedBypassReviewerBuilder.builder()
                .reviewerId(3_000_000_000L)
                .reviewerType(GitHubBypassReviewerType.TEAM)
                .mode(GitHubBypassMode.ALWAYS)
                .securityConfigurationId(3_000_000_000L)
                .build();
    }

    public static GitHubSecretScanningDelegatedBypassReviewerInput secretScanningDelegatedBypassReviewerInput() {
        return GitHubSecretScanningDelegatedBypassReviewerInputBuilder.builder()
                .reviewerId(3_000_000_000L)
                .reviewerType(GitHubBypassReviewerType.TEAM)
                .mode(GitHubBypassMode.ALWAYS)
                .build();
    }

    public static GitHubSetConfigurationAsDefaultForEnterprisePayload setConfigurationAsDefaultForEnterprisePayload() {
        return GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder.builder()
                .defaultForNewRepos(GitHubDefaultForNewRepos.ALL)
                .build();
    }

    public static GitHubSetConfigurationAsDefaultForEnterpriseResponse
            setConfigurationAsDefaultForEnterpriseResponse() {
        return GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder.builder()
                .defaultForNewRepos(GitHubDefaultForNewRepos.ALL)
                .configuration(codeSecurityConfiguration())
                .build();
    }

    public static GitHubSetConfigurationAsDefaultPayload setConfigurationAsDefaultPayload() {
        return GitHubSetConfigurationAsDefaultPayloadBuilder.builder()
                .defaultForNewRepos(GitHubDefaultForNewRepos.ALL)
                .build();
    }

    public static GitHubSetConfigurationAsDefaultResponse setConfigurationAsDefaultResponse() {
        return GitHubSetConfigurationAsDefaultResponseBuilder.builder()
                .defaultForNewRepos(GitHubDefaultForNewRepos.ALL)
                .configuration(codeSecurityConfiguration())
                .build();
    }

    public static GitHubUpdateConfigurationPayload updateConfigurationPayload() {
        return GitHubUpdateConfigurationPayloadBuilder.builder()
                .name("name")
                .description("description")
                .advancedSecurity(GitHubCodeSecurityAdvancedSecurity.ENABLED)
                .codeSecurity(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraph(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitAction(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitActionOptions(dependencyGraphAutosubmitActionOptions())
                .dependabotAlerts(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotReachability(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotSecurityUpdates(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetup(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetupOptions(OptionalNull.of(codeScanningDefaultSetupOptions()))
                .codeScanningOptions(OptionalNull.of(codeScanningOptions()))
                .codeScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanning(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedBypass(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedBypassOptions(secretScanningDelegatedBypassOptionsInput())
                .secretScanningValidityChecks(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningNonProviderPatterns(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecrets(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecretsPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningExtendedMetadata(GitHubCodeSecurityEnablement.ENABLED)
                .privateVulnerabilityReporting(GitHubCodeSecurityEnablement.ENABLED)
                .enforcement(GitHubCodeSecurityOrgEnforcement.ENFORCED)
                .build();
    }

    public static GitHubUpdateEnterpriseConfigurationPayload updateEnterpriseConfigurationPayload() {
        return GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder()
                .name("name")
                .description("description")
                .advancedSecurity(GitHubCodeSecurityAdvancedSecurity.ENABLED)
                .codeSecurity(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraph(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitAction(GitHubCodeSecurityEnablement.ENABLED)
                .dependencyGraphAutosubmitActionOptions(dependencyGraphAutosubmitActionOptions())
                .dependabotAlerts(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotReachability(GitHubCodeSecurityEnablement.ENABLED)
                .dependabotSecurityUpdates(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetup(GitHubCodeSecurityEnablement.ENABLED)
                .codeScanningDefaultSetupOptions(OptionalNull.of(codeScanningDefaultSetupOptions()))
                .codeScanningOptions(OptionalNull.of(codeScanningOptions()))
                .codeScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanning(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningValidityChecks(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningNonProviderPatterns(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecrets(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningGenericSecretsPushProtection(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningDelegatedAlertDismissal(GitHubCodeSecurityEnablement.ENABLED)
                .secretScanningExtendedMetadata(GitHubCodeSecurityEnablement.ENABLED)
                .privateVulnerabilityReporting(GitHubCodeSecurityEnablement.ENABLED)
                .enforcement(GitHubCodeSecurityEnforcement.ENFORCED)
                .build();
    }
}
