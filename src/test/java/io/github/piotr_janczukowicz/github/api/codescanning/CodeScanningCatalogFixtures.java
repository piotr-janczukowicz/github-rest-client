package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalRequestStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubAlertDismissalTimePeriod;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class CodeScanningCatalogFixtures {

    private CodeScanningCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCodeScanningAiScanEnablement codeScanningAiScanEnablement() {
        return GitHubCodeScanningAiScanEnablementBuilder.builder()
                .prScan(GitHubCodeScanningAiScanPrScan.ENABLED)
                .repositoryScan(GitHubCodeScanningAiScanPrScan.ENABLED)
                .scheduledRepositoryScan(GitHubCodeScanningAiScanEnablementScheduledRepositoryScan.ENABLED)
                .build();
    }

    public static GitHubCodeScanningAiScanEnablementUpdate codeScanningAiScanEnablementUpdate() {
        return GitHubCodeScanningAiScanEnablementUpdateBuilder.builder()
                .prScan(GitHubCodeScanningAiScanPrScan.ENABLED)
                .build();
    }

    public static GitHubCodeScanningAiScanOrgEnablementUpdate codeScanningAiScanOrgEnablementUpdate() {
        return GitHubCodeScanningAiScanOrgEnablementUpdateBuilder.builder()
                .prScan(GitHubCodeScanningAiScanPrScan.ENABLED)
                .build();
    }

    public static GitHubCodeScanningAiScanOrgSettings codeScanningAiScanOrgSettings() {
        return GitHubCodeScanningAiScanOrgSettingsBuilder.builder()
                .prScan(GitHubCodeScanningAiScanPrScan.ENABLED)
                .repositoryScan(GitHubCodeScanningAiScanPrScan.ENABLED)
                .build();
    }

    public static GitHubCodeScanningAlert codeScanningAlert() {
        return GitHubCodeScanningAlertBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .instancesUrl("instances_url")
                .state(GitHubCodeScanningAlertState.OPEN)
                .fixedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.simpleUser())
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedReason(GitHubCodeScanningAlertDismissedReason.FALSE_POSITIVE)
                .dismissedComment("dismissed_comment")
                .rule(codeScanningAlertRule())
                .tool(codeScanningAnalysisTool())
                .mostRecentInstance(codeScanningAlertInstance())
                .dismissalApprovedBy(CommonCatalogFixtures.simpleUser())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .linkedPullRequests(List.of(CommonCatalogFixtures.pullRequestSimple()))
                .linkedIssues(List.of(codeScanningAlertLinkedIssue()))
                .build();
    }

    public static GitHubCodeScanningAlertDismissalRequest codeScanningAlertDismissalRequest() {
        return GitHubCodeScanningAlertDismissalRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(3_000_000_000L)
                .repository(codeScanningAlertDismissalRequestRepository())
                .organization(codeScanningAlertDismissalRequestOrganization())
                .requester(codeScanningAlertDismissalRequestRequester())
                .requestType("request_type")
                .data(List.of(codeScanningAlertDismissalRequestData()))
                .resourceIdentifier("827efc6d56897b048c772eb4087f854f46256132")
                .status(GitHubCodeScanningAlertDismissalRequestStatus.PENDING)
                .requesterComment("requester_comment")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .responses(List.of(CommonCatalogFixtures.dismissalRequestResponse()))
                .url("https://api.github.com/repos/octo-org/smile/dismissal-requests/code-scanning/1")
                .htmlUrl("https://github.com/octo-org/smile/code-scanning/alerts/1")
                .build();
    }

    public static GitHubCodeScanningAlertDismissalRequestData codeScanningAlertDismissalRequestData() {
        return GitHubCodeScanningAlertDismissalRequestDataBuilder.builder()
                .reason("reason")
                .alertNumber("alert_number")
                .prReviewThreadId("pr_review_thread_id")
                .build();
    }

    public static GitHubCodeScanningAlertDismissalRequestOrganization codeScanningAlertDismissalRequestOrganization() {
        return GitHubCodeScanningAlertDismissalRequestOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubCodeScanningAlertDismissalRequestRepository codeScanningAlertDismissalRequestRepository() {
        return GitHubCodeScanningAlertDismissalRequestRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubCodeScanningAlertDismissalRequestRequester codeScanningAlertDismissalRequestRequester() {
        return GitHubCodeScanningAlertDismissalRequestRequesterBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubCodeScanningAlertInstance codeScanningAlertInstance() {
        return GitHubCodeScanningAlertInstanceBuilder.builder()
                .ref("ref")
                .analysisKey("analysis_key")
                .environment("environment")
                .category("category")
                .state(GitHubCodeScanningAlertState.OPEN)
                .commitSha("commit_sha")
                .message(codeScanningAlertInstanceMessage())
                .location(codeScanningAlertLocation())
                .htmlUrl("html_url")
                .classifications(List.of(GitHubCodeScanningAlertClassification.SOURCE))
                .build();
    }

    public static GitHubCodeScanningAlertInstanceList codeScanningAlertInstanceList() {
        return GitHubCodeScanningAlertInstanceListBuilder.builder()
                .ref("ref")
                .analysisKey("analysis_key")
                .environment("environment")
                .category("category")
                .state(GitHubCodeScanningAlertInstanceState.OPEN)
                .commitSha("commit_sha")
                .message(codeScanningAlertInstanceListMessage())
                .location(codeScanningAlertLocation())
                .htmlUrl("html_url")
                .classifications(List.of(GitHubCodeScanningAlertClassification.SOURCE))
                .build();
    }

    public static GitHubCodeScanningAlertInstanceListMessage codeScanningAlertInstanceListMessage() {
        return GitHubCodeScanningAlertInstanceListMessageBuilder.builder()
                .text("text")
                .build();
    }

    public static GitHubCodeScanningAlertInstanceMessage codeScanningAlertInstanceMessage() {
        return GitHubCodeScanningAlertInstanceMessageBuilder.builder()
                .text("text")
                .markdown("markdown")
                .build();
    }

    public static GitHubCodeScanningAlertItems codeScanningAlertItems() {
        return GitHubCodeScanningAlertItemsBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .instancesUrl("instances_url")
                .state(GitHubCodeScanningAlertState.OPEN)
                .fixedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.simpleUser())
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedReason(GitHubCodeScanningAlertDismissedReason.FALSE_POSITIVE)
                .dismissedComment("dismissed_comment")
                .rule(codeScanningAlertRuleSummary())
                .tool(codeScanningAnalysisTool())
                .mostRecentInstance(codeScanningAlertInstance())
                .dismissalApprovedBy(CommonCatalogFixtures.simpleUser())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .linkedPullRequests(List.of(pullRequestsOnAlerts()))
                .linkedIssues(List.of(codeScanningAlertLinkedIssue()))
                .build();
    }

    public static GitHubCodeScanningAlertLinkedIssue codeScanningAlertLinkedIssue() {
        return GitHubCodeScanningAlertLinkedIssueBuilder.builder()
                .number(1)
                .title("title")
                .state("state")
                .url("url")
                .htmlUrl("html_url")
                .repository(CommonCatalogFixtures.simpleRepository())
                .issueType(CommonCatalogFixtures.issueType())
                .build();
    }

    public static GitHubCodeScanningAlertLocation codeScanningAlertLocation() {
        return GitHubCodeScanningAlertLocationBuilder.builder()
                .path("path")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .build();
    }

    public static GitHubCodeScanningAlertRule codeScanningAlertRule() {
        return GitHubCodeScanningAlertRuleBuilder.builder()
                .id("id")
                .name("name")
                .severity(GitHubCodeScanningAlertRuleSeverity.NONE)
                .securitySeverityLevel(GitHubCodeScanningAlertRuleSecuritySeverityLevel.LOW)
                .description("description")
                .fullDescription("full_description")
                .tags(List.of("tag"))
                .help("help")
                .helpUri("help_uri")
                .build();
    }

    public static GitHubCodeScanningAlertRuleSummary codeScanningAlertRuleSummary() {
        return GitHubCodeScanningAlertRuleSummaryBuilder.builder()
                .id("id")
                .name("name")
                .severity(GitHubCodeScanningAlertRuleSummarySeverity.NONE)
                .securitySeverityLevel(GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel.LOW)
                .description("description")
                .fullDescription("full_description")
                .tags(List.of("tag"))
                .help("help")
                .helpUri("help_uri")
                .build();
    }

    public static GitHubCodeScanningAnalysis codeScanningAnalysis() {
        return GitHubCodeScanningAnalysisBuilder.builder()
                .ref("ref")
                .commitSha("0000000000000000000000000000000000000000")
                .analysisKey("analysis_key")
                .environment("environment")
                .category("category")
                .error("error reading field xyz")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resultsCount(1)
                .rulesCount(1)
                .id(3_000_000_000L)
                .url("url")
                .sarifId("6c81cd8e-b078-4ac3-a3be-1dad7dbd0b53")
                .tool(codeScanningAnalysisTool())
                .deletable(true)
                .warning("123 results were ignored")
                .build();
    }

    public static GitHubCodeScanningAnalysisDeletion codeScanningAnalysisDeletion() {
        return GitHubCodeScanningAnalysisDeletionBuilder.builder()
                .nextAnalysisUrl("next_analysis_url")
                .confirmDeleteUrl("confirm_delete_url")
                .build();
    }

    public static GitHubCodeScanningAnalysisTool codeScanningAnalysisTool() {
        return GitHubCodeScanningAnalysisToolBuilder.builder()
                .name("name")
                .version("version")
                .guid("guid")
                .build();
    }

    public static GitHubCodeScanningAutofix codeScanningAutofix() {
        return GitHubCodeScanningAutofixBuilder.builder()
                .status(GitHubCodeScanningAutofixStatus.PENDING)
                .description("description")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCodeScanningAutofixCommits codeScanningAutofixCommits() {
        return GitHubCodeScanningAutofixCommitsBuilder.builder()
                .targetRef("target_ref")
                .message("message")
                .build();
    }

    public static GitHubCodeScanningAutofixCommitsResponse codeScanningAutofixCommitsResponse() {
        return GitHubCodeScanningAutofixCommitsResponseBuilder.builder()
                .targetRef("target_ref")
                .sha("sha")
                .build();
    }

    public static GitHubCodeScanningCodeqlDatabase codeScanningCodeqlDatabase() {
        return GitHubCodeScanningCodeqlDatabaseBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .language("language")
                .uploader(CommonCatalogFixtures.simpleUser())
                .contentType("content_type")
                .size(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .commitOid("commit_oid")
                .build();
    }

    public static GitHubCodeScanningDefaultSetup codeScanningDefaultSetup() {
        return GitHubCodeScanningDefaultSetupBuilder.builder()
                .state(GitHubCodeScanningDefaultSetupState.CONFIGURED)
                .languages(List.of(GitHubCodeScanningDefaultSetupLanguage.ACTIONS))
                .runnerType(GitHubCodeScanningDefaultSetupRunnerType.STANDARD)
                .runnerLabel("code-scanning")
                .querySuite(GitHubCodeScanningDefaultSetupQuerySuite.DEFAULT)
                .threatModel(GitHubCodeScanningDefaultSetupThreatModel.REMOTE)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .schedule(GitHubCodeScanningDefaultSetupSchedule.WEEKLY)
                .build();
    }

    public static GitHubCodeScanningDefaultSetupUpdate codeScanningDefaultSetupUpdate() {
        return GitHubCodeScanningDefaultSetupUpdateBuilder.builder()
                .state(GitHubCodeScanningDefaultSetupUpdateState.CONFIGURED)
                .runnerType(GitHubCodeScanningDefaultSetupUpdateRunnerType.STANDARD)
                .runnerLabel(OptionalNull.of("code-scanning"))
                .querySuite(GitHubCodeScanningDefaultSetupUpdateQuerySuite.DEFAULT)
                .threatModel(GitHubCodeScanningDefaultSetupUpdateThreatModel.REMOTE)
                .languages(List.of(GitHubCodeScanningDefaultSetupUpdateLanguage.ACTIONS))
                .build();
    }

    public static GitHubCodeScanningDefaultSetupUpdateResponse codeScanningDefaultSetupUpdateResponse() {
        return GitHubCodeScanningDefaultSetupUpdateResponseBuilder.builder()
                .runId(3_000_000_000L)
                .runUrl("run_url")
                .build();
    }

    public static GitHubCodeScanningOrganizationAlertItems codeScanningOrganizationAlertItems() {
        return GitHubCodeScanningOrganizationAlertItemsBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .instancesUrl("instances_url")
                .state(GitHubCodeScanningAlertState.OPEN)
                .fixedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedBy(CommonCatalogFixtures.simpleUser())
                .dismissedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dismissedReason(GitHubCodeScanningAlertDismissedReason.FALSE_POSITIVE)
                .dismissedComment("dismissed_comment")
                .rule(codeScanningAlertRuleSummary())
                .tool(codeScanningAnalysisTool())
                .mostRecentInstance(codeScanningAlertInstance())
                .repository(CommonCatalogFixtures.simpleRepository())
                .dismissalApprovedBy(CommonCatalogFixtures.simpleUser())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .build();
    }

    public static GitHubCodeScanningSarifsReceipt codeScanningSarifsReceipt() {
        return GitHubCodeScanningSarifsReceiptBuilder.builder()
                .id("6c81cd8e-b078-4ac3-a3be-1dad7dbd0b53")
                .url("url")
                .build();
    }

    public static GitHubCodeScanningSarifsStatus codeScanningSarifsStatus() {
        return GitHubCodeScanningSarifsStatusBuilder.builder()
                .processingStatus(GitHubCodeScanningSarifsStatusProcessingStatus.PENDING)
                .analysesUrl("analyses_url")
                .errors(List.of("error"))
                .build();
    }

    public static GitHubCodeScanningVariantAnalysis codeScanningVariantAnalysis() {
        return GitHubCodeScanningVariantAnalysisBuilder.builder()
                .id(3_000_000_000L)
                .controllerRepo(CommonCatalogFixtures.simpleRepository())
                .actor(CommonCatalogFixtures.simpleUser())
                .queryLanguage(GitHubCodeScanningVariantAnalysisLanguage.ACTIONS)
                .queryPackUrl("query_pack_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .status(GitHubCodeScanningVariantAnalysisOverallStatus.IN_PROGRESS)
                .actionsWorkflowRunId(3_000_000_000L)
                .failureReason(GitHubCodeScanningVariantAnalysisFailureReason.NO_REPOS_QUERIED)
                .scannedRepositories(List.of(codeScanningVariantAnalysisScannedRepository()))
                .skippedRepositories(codeScanningVariantAnalysisSkippedRepositories())
                .build();
    }

    public static GitHubCodeScanningVariantAnalysisRepoTask codeScanningVariantAnalysisRepoTask() {
        return GitHubCodeScanningVariantAnalysisRepoTaskBuilder.builder()
                .repository(CommonCatalogFixtures.simpleRepository())
                .analysisStatus(GitHubCodeScanningVariantAnalysisStatus.PENDING)
                .artifactSizeInBytes(3_000_000_000L)
                .resultCount(1)
                .failureMessage("failure_message")
                .databaseCommitSha("database_commit_sha")
                .sourceLocationPrefix("source_location_prefix")
                .artifactUrl("artifact_url")
                .build();
    }

    public static GitHubCodeScanningVariantAnalysisRepository codeScanningVariantAnalysisRepository() {
        return GitHubCodeScanningVariantAnalysisRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("Hello-World")
                .fullName("octocat/Hello-World")
                .isPrivate(true)
                .stargazersCount(1)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCodeScanningVariantAnalysisScannedRepository codeScanningVariantAnalysisScannedRepository() {
        return GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder.builder()
                .repository(codeScanningVariantAnalysisRepository())
                .analysisStatus(GitHubCodeScanningVariantAnalysisStatus.PENDING)
                .resultCount(1)
                .artifactSizeInBytes(3_000_000_000L)
                .failureMessage("failure_message")
                .build();
    }

    public static GitHubCodeScanningVariantAnalysisSkippedRepoGroup codeScanningVariantAnalysisSkippedRepoGroup() {
        return GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder.builder()
                .repositoryCount(1)
                .repositories(List.of(codeScanningVariantAnalysisRepository()))
                .build();
    }

    public static GitHubCodeScanningVariantAnalysisSkippedRepositories
            codeScanningVariantAnalysisSkippedRepositories() {
        return GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder.builder()
                .accessMismatchRepos(codeScanningVariantAnalysisSkippedRepoGroup())
                .notFoundRepos(codeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos())
                .noCodeqlDbRepos(codeScanningVariantAnalysisSkippedRepoGroup())
                .overLimitRepos(codeScanningVariantAnalysisSkippedRepoGroup())
                .build();
    }

    public static GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos
            codeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos() {
        return GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder.builder()
                .repositoryCount(1)
                .repositoryFullNames(List.of("repository_full_name"))
                .build();
    }

    public static GitHubCreateAgenticAutofixPayload createAgenticAutofixPayload() {
        return GitHubCreateAgenticAutofixPayloadBuilder.builder()
                .alertNumbers(List.of(1))
                .build();
    }

    public static GitHubCreateVariantAnalysisPayload createVariantAnalysisPayload() {
        return GitHubCreateVariantAnalysisPayloadBuilder.builder()
                .language(GitHubCodeScanningVariantAnalysisLanguage.ACTIONS)
                .queryPack("query_pack")
                .repositories(List.of("repository"))
                .build();
    }

    public static GitHubDeleteAnalysisFilter deleteAnalysisFilter() {
        return GitHubDeleteAnalysisFilterBuilder.builder()
                .confirmDelete("confirm_delete")
                .build();
    }

    public static GitHubListAlertInstancesFilter listAlertInstancesFilter() {
        return GitHubListAlertInstancesFilterBuilder.builder().ref("ref").pr(1).build();
    }

    public static GitHubListAlertsForEnterpriseFilter listAlertsForEnterpriseFilter() {
        return GitHubListAlertsForEnterpriseFilterBuilder.builder()
                .toolName("tool_name")
                .toolGuid("tool_guid")
                .direction(GitHubDirection.ASC)
                .state(GitHubCodeScanningAlertStateQuery.OPEN)
                .sort(GitHubListAlertsForEnterpriseSort.CREATED)
                .assignees("assignees")
                .build();
    }

    public static GitHubListAlertsForOrgFilter listAlertsForOrgFilter() {
        return GitHubListAlertsForOrgFilterBuilder.builder()
                .toolName("tool_name")
                .toolGuid("tool_guid")
                .direction(GitHubDirection.ASC)
                .state(GitHubCodeScanningAlertStateQuery.OPEN)
                .sort(GitHubListAlertsForOrgSort.CREATED)
                .severity(GitHubCodeScanningAlertSeverity.CRITICAL)
                .assignees("assignees")
                .build();
    }

    public static GitHubListAlertsForRepoFilter listAlertsForRepoFilter() {
        return GitHubListAlertsForRepoFilterBuilder.builder()
                .toolName("tool_name")
                .toolGuid("tool_guid")
                .ref("ref")
                .pr(1)
                .direction(GitHubDirection.ASC)
                .sort(GitHubListAlertsForRepoSort.CREATED)
                .state(GitHubCodeScanningAlertStateQuery.OPEN)
                .severity(GitHubCodeScanningAlertSeverity.CRITICAL)
                .assignees("assignees")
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

    public static GitHubListOrgDismissalRequestsFilter listOrgDismissalRequestsFilter() {
        return GitHubListOrgDismissalRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubAlertDismissalTimePeriod.HOUR)
                .requestStatus(GitHubAlertDismissalRequestStatus.OPEN)
                .repositoryName("repository_name")
                .build();
    }

    public static GitHubListRecentAnalysesFilter listRecentAnalysesFilter() {
        return GitHubListRecentAnalysesFilterBuilder.builder()
                .toolName("tool_name")
                .toolGuid("tool_guid")
                .pr(1)
                .ref("ref")
                .sarifId("6c81cd8e-b078-4ac3-a3be-1dad7dbd0b53")
                .direction(GitHubDirection.ASC)
                .sort(GitHubListRecentAnalysesSort.CREATED)
                .build();
    }

    public static GitHubPullRequestsOnAlerts pullRequestsOnAlerts() {
        return GitHubPullRequestsOnAlertsBuilder.builder()
                .number(1)
                .id(3_000_000_000L)
                .repository(CommonCatalogFixtures.simpleRepository())
                .title("title")
                .state(GitHubPullRequestsOnAlertsState.OPEN)
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .url("url")
                .draft(true)
                .build();
    }

    public static GitHubReviewDismissalRequestPayload reviewDismissalRequestPayload() {
        return GitHubReviewDismissalRequestPayloadBuilder.builder()
                .status(GitHubReviewDismissalRequestStatus.APPROVE)
                .message("message")
                .build();
    }

    public static GitHubUpdateAlertPayload updateAlertPayload() {
        return GitHubUpdateAlertPayloadBuilder.builder()
                .state(GitHubCodeScanningAlertSetState.OPEN)
                .dismissedReason(OptionalNull.of(GitHubCodeScanningAlertDismissedReason.FALSE_POSITIVE))
                .dismissedComment(OptionalNull.of("dismissed_comment"))
                .createRequest(true)
                .build();
    }

    public static GitHubUploadSarifPayload uploadSarifPayload() {
        return GitHubUploadSarifPayloadBuilder.builder()
                .commitSha("0000000000000000000000000000000000000000")
                .ref("refs/heads/main")
                .sarif("sarif")
                .checkoutUri("file:///github/workspace/")
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .toolName("tool_name")
                .validate(true)
                .build();
    }
}
