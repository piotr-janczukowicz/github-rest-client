package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalTimePeriod;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteTimePeriod;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class DependabotCatalogFixtures {

    private DependabotCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateDismissalRequestPayload createDismissalRequestPayload() {
        return GitHubCreateDismissalRequestPayloadBuilder.builder()
                .dismissedReason(GitHubCreateDismissalRequestDismissedReason.FIX_STARTED)
                .dismissedComment("dismissed_comment")
                .build();
    }

    public static GitHubCreateOrUpdateOrgSecretPayload createOrUpdateOrgSecretPayload() {
        return GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .visibility(GitHubDependabotSecretVisibility.ALL)
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubCreateOrUpdateRepoSecretPayload createOrUpdateRepoSecretPayload() {
        return GitHubCreateOrUpdateRepoSecretPayloadBuilder.builder()
                .encryptedValue("AA==")
                .keyId("key_id")
                .build();
    }

    public static GitHubDependabotAlert dependabotAlert() {
        return GitHubDependabotAlertBuilder.builder()
                .number(1)
                .state(GitHubDependabotAlertState.AUTO_DISMISSED)
                .dependency(dependabotAlertDependency())
                .securityAdvisory(dependabotAlertSecurityAdvisory())
                .securityVulnerability(dependabotAlertSecurityVulnerability())
                .url("url")
                .htmlUrl("html_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.simpleUser())
                .dismissedReason(GitHubDependabotAlertDismissedReason.FIX_STARTED)
                .dismissedComment("dismissed_comment")
                .fixedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .autoDismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissalRequest(dependabotAlertDismissalRequest())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .reachability(dependabotAlertReachability())
                .build();
    }

    public static GitHubDependabotAlertAgentAssignment dependabotAlertAgentAssignment() {
        return GitHubDependabotAlertAgentAssignmentBuilder.builder()
                .customInstructions("custom_instructions")
                .customAgent("custom_agent")
                .model("model")
                .build();
    }

    public static GitHubDependabotAlertDependency dependabotAlertDependency() {
        return GitHubDependabotAlertDependencyBuilder.builder()
                .packageValue(dependabotAlertPackage())
                .manifestPath("manifest_path")
                .versionRequirement("version_requirement")
                .scope(GitHubDependabotAlertDependencyScope.DEVELOPMENT)
                .relationship(GitHubDependabotAlertDependencyRelationship.UNKNOWN)
                .build();
    }

    public static GitHubDependabotAlertDismissalRequest dependabotAlertDismissalRequest() {
        return GitHubDependabotAlertDismissalRequestBuilder.builder()
                .id(3_000_000_000L)
                .status(GitHubDependabotAlertDismissalRequestStatus.PENDING)
                .requester(dependabotAlertDismissalRequestRequester())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .build();
    }

    public static GitHubDependabotAlertDismissalRequestRequester dependabotAlertDismissalRequestRequester() {
        return GitHubDependabotAlertDismissalRequestRequesterBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .build();
    }

    public static GitHubDependabotAlertFirstPatchedVersion dependabotAlertFirstPatchedVersion() {
        return GitHubDependabotAlertFirstPatchedVersionBuilder.builder()
                .identifier("identifier")
                .build();
    }

    public static GitHubDependabotAlertPackage dependabotAlertPackage() {
        return GitHubDependabotAlertPackageBuilder.builder()
                .ecosystem("ecosystem")
                .name("name")
                .build();
    }

    public static GitHubDependabotAlertReachability dependabotAlertReachability() {
        return GitHubDependabotAlertReachabilityBuilder.builder()
                .verdict(GitHubDependabotAlertReachabilityVerdict.REACHABLE)
                .reason(GitHubDependabotAlertReachabilityReason.UNKNOWN)
                .build();
    }

    public static GitHubDependabotAlertSecurityAdvisory dependabotAlertSecurityAdvisory() {
        return GitHubDependabotAlertSecurityAdvisoryBuilder.builder()
                .ghsaId("ghsa_id")
                .cveId("cve_id")
                .summary("summary")
                .description("description")
                .vulnerabilities(List.of(dependabotAlertSecurityVulnerability()))
                .severity(GitHubDependabotAlertSeverity.LOW)
                .classification(GitHubDependabotAlertClassification.GENERAL)
                .cvssSeverities(CommonCatalogFixtures.cvssSeverities())
                .epss(CommonCatalogFixtures.securityAdvisoryEpss())
                .cwes(List.of(dependabotAlertSecurityAdvisoryCwe()))
                .identifiers(List.of(dependabotAlertSecurityAdvisoryIdentifier()))
                .references(List.of(dependabotAlertSecurityAdvisoryReference()))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .withdrawnAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubDependabotAlertSecurityAdvisoryCwe dependabotAlertSecurityAdvisoryCwe() {
        return GitHubDependabotAlertSecurityAdvisoryCweBuilder.builder()
                .cweId("cwe_id")
                .name("name")
                .build();
    }

    public static GitHubDependabotAlertSecurityAdvisoryIdentifier dependabotAlertSecurityAdvisoryIdentifier() {
        return GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder.builder()
                .type(GitHubDependabotAlertSecurityAdvisoryIdentifierType.CVE)
                .value("value")
                .build();
    }

    public static GitHubDependabotAlertSecurityAdvisoryReference dependabotAlertSecurityAdvisoryReference() {
        return GitHubDependabotAlertSecurityAdvisoryReferenceBuilder.builder()
                .url("url")
                .build();
    }

    public static GitHubDependabotAlertSecurityVulnerability dependabotAlertSecurityVulnerability() {
        return GitHubDependabotAlertSecurityVulnerabilityBuilder.builder()
                .packageValue(dependabotAlertPackage())
                .severity(GitHubDependabotAlertSeverity.LOW)
                .vulnerableVersionRange("vulnerable_version_range")
                .firstPatchedVersion(dependabotAlertFirstPatchedVersion())
                .build();
    }

    public static GitHubDependabotAlertWithRepository dependabotAlertWithRepository() {
        return GitHubDependabotAlertWithRepositoryBuilder.builder()
                .number(1)
                .state(GitHubDependabotAlertState.AUTO_DISMISSED)
                .dependency(dependabotAlertDependency())
                .securityAdvisory(dependabotAlertSecurityAdvisory())
                .securityVulnerability(dependabotAlertSecurityVulnerability())
                .url("url")
                .htmlUrl("html_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.simpleUser())
                .dismissedReason(GitHubDependabotAlertDismissedReason.FIX_STARTED)
                .dismissedComment("dismissed_comment")
                .fixedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .autoDismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissalRequest(dependabotAlertDismissalRequest())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .reachability(dependabotAlertWithRepositoryReachability())
                .repository(CommonCatalogFixtures.simpleRepository())
                .build();
    }

    public static GitHubDependabotAlertWithRepositoryReachability dependabotAlertWithRepositoryReachability() {
        return GitHubDependabotAlertWithRepositoryReachabilityBuilder.builder()
                .verdict(GitHubDependabotAlertWithRepositoryReachabilityVerdict.REACHABLE)
                .reason(GitHubDependabotAlertWithRepositoryReachabilityReason.UNKNOWN)
                .build();
    }

    public static GitHubDependabotDismissalRequest dependabotDismissalRequest() {
        return GitHubDependabotDismissalRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(3_000_000_000L)
                .repository(dependabotDismissalRequestRepository())
                .organization(dependabotDismissalRequestOrganization())
                .requester(dependabotDismissalRequestRequester())
                .requestType("request_type")
                .data(List.of(dependabotDismissalRequestData()))
                .resourceIdentifier("123")
                .status(GitHubDependabotDismissalRequestStatus.PENDING)
                .requesterComment("requester_comment")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .responses(List.of(CommonCatalogFixtures.dismissalRequestResponse()))
                .url("https://api.github.com/repos/octo-org/smile/dismissal-requests/dependabot/1")
                .htmlUrl("https://github.com/octo-org/smile/security/dependabot/1")
                .build();
    }

    public static GitHubDependabotDismissalRequestData dependabotDismissalRequestData() {
        return GitHubDependabotDismissalRequestDataBuilder.builder()
                .reason("reason")
                .alertNumber("alert_number")
                .alertTitle("alert_title")
                .build();
    }

    public static GitHubDependabotDismissalRequestOrganization dependabotDismissalRequestOrganization() {
        return GitHubDependabotDismissalRequestOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubDependabotDismissalRequestRepository dependabotDismissalRequestRepository() {
        return GitHubDependabotDismissalRequestRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubDependabotDismissalRequestRequester dependabotDismissalRequestRequester() {
        return GitHubDependabotDismissalRequestRequesterBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubDependabotMultiEcosystemGroupUpdate dependabotMultiEcosystemGroupUpdate() {
        return GitHubDependabotMultiEcosystemGroupUpdateBuilder.builder()
                .multiEcosystemGroup("frontend")
                .jobs(List.of(dependabotUpdateJob()))
                .build();
    }

    public static GitHubDependabotPublicKey dependabotPublicKey() {
        return GitHubDependabotPublicKeyBuilder.builder()
                .keyId("1234567")
                .key("hBT5WZEj8ZoOv6TYJsfWq7MxTEQopZO5/IT3ZCVQPzs=")
                .build();
    }

    public static GitHubDependabotRepositoryAccessDetails dependabotRepositoryAccessDetails() {
        return GitHubDependabotRepositoryAccessDetailsBuilder.builder()
                .defaultLevel(GitHubDependabotRepositoryAccessDefaultLevel.PUBLIC)
                .accessibleRepositories(List.of(CommonCatalogFixtures.simpleRepository()))
                .build();
    }

    public static GitHubDependabotRunnerSettings dependabotRunnerSettings() {
        return GitHubDependabotRunnerSettingsBuilder.builder()
                .runnerType(GitHubDependabotRunnerSettingsRunnerType.STANDARD)
                .runnerLabels(List.of("runner_label"))
                .runnerGroup("runner_group")
                .build();
    }

    public static GitHubDependabotSecret dependabotSecret() {
        return GitHubDependabotSecretBuilder.builder()
                .name("MY_ARTIFACTORY_PASSWORD")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubDependabotSecretsPage dependabotSecretsPage() {
        return GitHubDependabotSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(dependabotSecret()))
                .build();
    }

    public static GitHubDependabotSelectedRepositoriesPage dependabotSelectedRepositoriesPage() {
        return GitHubDependabotSelectedRepositoriesPageBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubDependabotUpdateJob dependabotUpdateJob() {
        return GitHubDependabotUpdateJobBuilder.builder()
                .jobId(3_000_000_000L)
                .updateConfigId(3_000_000_000L)
                .status(GitHubDependabotUpdateJobStatus.QUEUED)
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .trigger(GitHubDependabotUpdateJobTrigger.API)
                .packageEcosystem("npm")
                .directories(List.of("directory"))
                .targetBranch("main")
                .multiEcosystemGroup("multi_ecosystem_group")
                .pullRequests(List.of(1))
                .errors(List.of(dependabotUpdateJobError()))
                .htmlUrl("https://github.com/octo-org/octo-repo/network/updates/9001")
                .build();
    }

    public static GitHubDependabotUpdateJobError dependabotUpdateJobError() {
        return GitHubDependabotUpdateJobErrorBuilder.builder()
                .type("dependency_file_not_found")
                .message("No package.json in /")
                .build();
    }

    public static GitHubListAlertsForEnterpriseFilter listAlertsForEnterpriseFilter() {
        return GitHubListAlertsForEnterpriseFilterBuilder.builder()
                .classification("classification")
                .state("state")
                .severity("severity")
                .ecosystem("ecosystem")
                .packageValue("package")
                .epssPercentage("epss_percentage")
                .has(List.of("patch"))
                .assignee("assignee")
                .scope(GitHubDependabotAlertScope.DEVELOPMENT)
                .relationship("relationship")
                .sort(GitHubDependabotAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListAlertsForOrgFilter listAlertsForOrgFilter() {
        return GitHubListAlertsForOrgFilterBuilder.builder()
                .classification("classification")
                .state("state")
                .severity("severity")
                .ecosystem("ecosystem")
                .packageValue("package")
                .epssPercentage("epss_percentage")
                .artifactRegistryUrl("artifact_registry_url")
                .artifactRegistry("artifact_registry")
                .has(List.of("patch"))
                .assignee("assignee")
                .runtimeRisk("runtime_risk")
                .scope(GitHubDependabotAlertScope.DEVELOPMENT)
                .relationship("relationship")
                .sort(GitHubDependabotAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListDependabotAlertsForRepoFilter listDependabotAlertsForRepoFilter() {
        return GitHubListDependabotAlertsForRepoFilterBuilder.builder()
                .classification("classification")
                .state("state")
                .severity("severity")
                .ecosystem("ecosystem")
                .packageValue("package")
                .manifest("manifest")
                .epssPercentage("epss_percentage")
                .has(List.of("patch"))
                .assignee("assignee")
                .scope(GitHubDependabotAlertScope.DEVELOPMENT)
                .relationship("relationship")
                .sort(GitHubDependabotAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListDismissalRequestsForOrgFilter listDismissalRequestsForOrgFilter() {
        return GitHubListDismissalRequestsForOrgFilterBuilder.builder()
                .repositoryName("repository_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubRuleSuiteTimePeriod.HOUR)
                .requestStatus(GitHubDismissalRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListDismissalRequestsForRepoFilter listDismissalRequestsForRepoFilter() {
        return GitHubListDismissalRequestsForRepoFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubAlertDismissalTimePeriod.HOUR)
                .requestStatus(GitHubAlertDismissalRequestStatus.OPEN)
                .build();
    }

    public static GitHubOrgDependabotSecret orgDependabotSecret() {
        return GitHubOrgDependabotSecretBuilder.builder()
                .name("SECRET_TOKEN")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .visibility(GitHubDependabotSecretVisibility.ALL)
                .selectedRepositoriesUrl(
                        "https://api.github.com/organizations/org/dependabot/secrets/my_secret/repositories")
                .build();
    }

    public static GitHubOrgDependabotSecretsPage orgDependabotSecretsPage() {
        return GitHubOrgDependabotSecretsPageBuilder.builder()
                .totalCount(1)
                .secrets(List.of(orgDependabotSecret()))
                .build();
    }

    public static GitHubReviewDismissalRequestPayload reviewDismissalRequestPayload() {
        return GitHubReviewDismissalRequestPayloadBuilder.builder()
                .status(GitHubReviewDismissalRequestStatus.APPROVE)
                .message("message")
                .build();
    }

    public static GitHubReviewDismissalRequestResult reviewDismissalRequestResult() {
        return GitHubReviewDismissalRequestResultBuilder.builder()
                .dismissalReviewId(3_000_000_000L)
                .build();
    }

    public static GitHubSetRepositoryAccessDefaultLevelPayload setRepositoryAccessDefaultLevelPayload() {
        return GitHubSetRepositoryAccessDefaultLevelPayloadBuilder.builder()
                .defaultLevel(GitHubDependabotRepositoryAccessDefaultLevel.PUBLIC)
                .build();
    }

    public static GitHubSetRepositoryRunnerSettingsPayload setRepositoryRunnerSettingsPayload() {
        return GitHubSetRepositoryRunnerSettingsPayloadBuilder.builder()
                .runnerType(GitHubSetRepositoryRunnerSettingsRunnerType.STANDARD)
                .runnerLabels(List.of("runner_label"))
                .runnerGroup(OptionalNull.of("runner_group"))
                .build();
    }

    public static GitHubSetSelectedReposForOrgSecretPayload setSelectedReposForOrgSecretPayload() {
        return GitHubSetSelectedReposForOrgSecretPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubTriggerVersionUpdatePayload triggerVersionUpdatePayload() {
        return GitHubTriggerVersionUpdatePayloadBuilder.builder()
                .packageEcosystem("package_ecosystem")
                .directory("directory")
                .targetBranch("target_branch")
                .build();
    }

    public static GitHubUpdateAlertPayload updateAlertPayload() {
        return GitHubUpdateAlertPayloadBuilder.builder()
                .state(GitHubDependabotAlertUpdateState.DISMISSED)
                .dismissedReason(GitHubDependabotAlertDismissedReason.FIX_STARTED)
                .dismissedComment("dismissed_comment")
                .agentAssignment(dependabotAlertAgentAssignment())
                .build();
    }

    public static GitHubUpdateRepositoryAccessPayload updateRepositoryAccessPayload() {
        return GitHubUpdateRepositoryAccessPayloadBuilder.builder()
                .repositoryIdsToAdd(List.of(3_000_000_000L))
                .repositoryIdsToRemove(List.of(3_000_000_000L))
                .build();
    }
}
