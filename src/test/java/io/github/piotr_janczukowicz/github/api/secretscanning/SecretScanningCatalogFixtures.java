package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class SecretScanningCatalogFixtures {

    private SecretScanningCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubBulkCreateEnterpriseCustomPatternsPayload bulkCreateEnterpriseCustomPatternsPayload() {
        return GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToCreate()))
                .build();
    }

    public static GitHubBulkCreateEnterpriseCustomPatternsResult bulkCreateEnterpriseCustomPatternsResult() {
        return GitHubBulkCreateEnterpriseCustomPatternsResultBuilder.builder()
                .createdPatterns(List.of(secretScanningCustomPattern()))
                .build();
    }

    public static GitHubBulkCreateSecretScanningCustomPatternsPayload bulkCreateSecretScanningCustomPatternsPayload() {
        return GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToCreate()))
                .build();
    }

    public static GitHubBulkCreateSecretScanningCustomPatternsResult bulkCreateSecretScanningCustomPatternsResult() {
        return GitHubBulkCreateSecretScanningCustomPatternsResultBuilder.builder()
                .createdPatterns(List.of(secretScanningCustomPattern()))
                .build();
    }

    public static GitHubBulkDeleteEnterpriseCustomPatternsPayload bulkDeleteEnterpriseCustomPatternsPayload() {
        return GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToDelete()))
                .postDeleteAction(GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction.DELETE_ALERTS)
                .build();
    }

    public static GitHubBulkDeleteSecretScanningCustomPatternsPayload bulkDeleteSecretScanningCustomPatternsPayload() {
        return GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToDelete()))
                .postDeleteAction(GitHubSecretScanningCustomPatternPostDeleteAction.DELETE_ALERTS)
                .build();
    }

    public static GitHubBulkDryRunEnterpriseCustomPatternsPayload bulkDryRunEnterpriseCustomPatternsPayload() {
        return GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToDryRun()))
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubBulkDryRunEnterpriseCustomPatternsResponse bulkDryRunEnterpriseCustomPatternsResponse() {
        return GitHubBulkDryRunEnterpriseCustomPatternsResponseBuilder.builder()
                .dryRunId(3_000_000_000L)
                .build();
    }

    public static GitHubBulkDryRunOrgCustomPatternsPayload bulkDryRunOrgCustomPatternsPayload() {
        return GitHubBulkDryRunOrgCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToDryRun()))
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubBulkDryRunOrgCustomPatternsResponse bulkDryRunOrgCustomPatternsResponse() {
        return GitHubBulkDryRunOrgCustomPatternsResponseBuilder.builder()
                .dryRunId(3_000_000_000L)
                .build();
    }

    public static GitHubBulkDryRunRepoCustomPatternsPayload bulkDryRunRepoCustomPatternsPayload() {
        return GitHubBulkDryRunRepoCustomPatternsPayloadBuilder.builder()
                .patterns(List.of(secretScanningCustomPatternToDryRun()))
                .build();
    }

    public static GitHubBulkDryRunRepoCustomPatternsResponse bulkDryRunRepoCustomPatternsResponse() {
        return GitHubBulkDryRunRepoCustomPatternsResponseBuilder.builder()
                .dryRunId(3_000_000_000L)
                .build();
    }

    public static GitHubCancelBulkDryRunEnterpriseCustomPatternsResponse
            cancelBulkDryRunEnterpriseCustomPatternsResponse() {
        return GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseBuilder.builder()
                .dryRunId(3_000_000_000L)
                .status(GitHubCancelBulkDryRunEnterpriseCustomPatternsResponseStatus.CANCELLING)
                .build();
    }

    public static GitHubCancelBulkDryRunOrgCustomPatternsResponse cancelBulkDryRunOrgCustomPatternsResponse() {
        return GitHubCancelBulkDryRunOrgCustomPatternsResponseBuilder.builder()
                .dryRunId(3_000_000_000L)
                .status(GitHubCancelBulkDryRunOrgCustomPatternsResponseStatus.CANCELLING)
                .build();
    }

    public static GitHubCancelBulkDryRunRepoCustomPatternsResponse cancelBulkDryRunRepoCustomPatternsResponse() {
        return GitHubCancelBulkDryRunRepoCustomPatternsResponseBuilder.builder()
                .dryRunId(3_000_000_000L)
                .status(GitHubCancelBulkDryRunRepoCustomPatternsResponseStatus.CANCELLING)
                .build();
    }

    public static GitHubCreatePushProtectionBypassPayload createPushProtectionBypassPayload() {
        return GitHubCreatePushProtectionBypassPayloadBuilder.builder()
                .reason(GitHubSecretScanningPushProtectionBypassReason.FALSE_POSITIVE)
                .placeholderId("placeholder_id")
                .build();
    }

    public static GitHubGetSecretScanningAlertFilter getSecretScanningAlertFilter() {
        return GitHubGetSecretScanningAlertFilterBuilder.builder()
                .hideSecret(true)
                .build();
    }

    public static GitHubListAlertsForEnterpriseFilter listAlertsForEnterpriseFilter() {
        return GitHubListAlertsForEnterpriseFilterBuilder.builder()
                .state(GitHubSecretScanningAlertState.OPEN)
                .secretType("secret_type")
                .excludeSecretTypes("exclude_secret_types")
                .excludeProviders("exclude_providers")
                .providers("providers")
                .resolution("resolution")
                .assignee("assignee")
                .sort(GitHubSecretScanningAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .validity("validity")
                .isPubliclyLeaked(true)
                .isMultiRepo(true)
                .hideSecret(true)
                .isBypassed(true)
                .includedMetadata("included_metadata")
                .ownerEmailHash("owner_email_hash")
                .build();
    }

    public static GitHubListEnterpriseBypassRequestsFilter listEnterpriseBypassRequestsFilter() {
        return GitHubListEnterpriseBypassRequestsFilterBuilder.builder()
                .organizationName("organization_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubListEnterpriseBypassRequestsTimePeriod.HOUR)
                .requestStatus(GitHubListEnterpriseBypassRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListEnterpriseCustomPatternsFilter listEnterpriseCustomPatternsFilter() {
        return GitHubListEnterpriseCustomPatternsFilterBuilder.builder()
                .state(GitHubSecretScanningCustomPatternState.PUBLISHED)
                .pushProtection(GitHubSecretScanningCustomPatternPushProtection.ENABLED)
                .dryRunStatus(GitHubListEnterpriseCustomPatternsDryRunStatus.PENDING)
                .sort(GitHubSecretScanningCustomPatternSort.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListEnterpriseDismissalRequestsFilter listEnterpriseDismissalRequestsFilter() {
        return GitHubListEnterpriseDismissalRequestsFilterBuilder.builder()
                .organizationName("organization_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubListEnterpriseDismissalRequestsTimePeriod.HOUR)
                .requestStatus(GitHubListEnterpriseDismissalRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListOrgBypassRequestsFilter listOrgBypassRequestsFilter() {
        return GitHubListOrgBypassRequestsFilterBuilder.builder()
                .repositoryName("repository_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubListOrgBypassRequestsTimePeriod.HOUR)
                .requestStatus(GitHubListOrgBypassRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListOrgDismissalRequestsFilter listOrgDismissalRequestsFilter() {
        return GitHubListOrgDismissalRequestsFilterBuilder.builder()
                .repositoryName("repository_name")
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubListOrgDismissalRequestsTimePeriod.HOUR)
                .requestStatus(GitHubListOrgDismissalRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListPublicMonitoringAlertsForEnterpriseFilter listPublicMonitoringAlertsForEnterpriseFilter() {
        return GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder.builder()
                .direction(GitHubDirection.ASC)
                .repository("repository")
                .secretAuthor("secret_author")
                .secretType("secret_type")
                .attribution(GitHubListPublicMonitoringAlertsForEnterpriseAttribution.MEMBER_ACTIVITY)
                .validity("validity")
                .build();
    }

    public static GitHubListRepoBypassRequestsFilter listRepoBypassRequestsFilter() {
        return GitHubListRepoBypassRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubListRepoBypassRequestsTimePeriod.HOUR)
                .requestStatus(GitHubListRepoBypassRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListRepoDismissalRequestsFilter listRepoDismissalRequestsFilter() {
        return GitHubListRepoDismissalRequestsFilterBuilder.builder()
                .reviewer("reviewer")
                .requester("requester")
                .timePeriod(GitHubListRepoDismissalRequestsTimePeriod.HOUR)
                .requestStatus(GitHubListRepoDismissalRequestStatus.COMPLETED)
                .build();
    }

    public static GitHubListSecretScanningAlertsFilter listSecretScanningAlertsFilter() {
        return GitHubListSecretScanningAlertsFilterBuilder.builder()
                .state(GitHubSecretScanningAlertState.OPEN)
                .secretType("secret_type")
                .excludeSecretTypes("exclude_secret_types")
                .excludeProviders("exclude_providers")
                .providers("providers")
                .resolution("resolution")
                .assignee("assignee")
                .sort(GitHubSecretScanningAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .validity("validity")
                .isPubliclyLeaked(true)
                .isMultiRepo(true)
                .hideSecret(true)
                .isBypassed(true)
                .includedMetadata("included_metadata")
                .ownerEmailHash("owner_email_hash")
                .build();
    }

    public static GitHubListSecretScanningCustomPatternsFilter listSecretScanningCustomPatternsFilter() {
        return GitHubListSecretScanningCustomPatternsFilterBuilder.builder()
                .state(GitHubSecretScanningCustomPatternState.PUBLISHED)
                .pushProtection(GitHubSecretScanningCustomPatternPushProtection.ENABLED)
                .dryRunStatus(GitHubListSecretScanningCustomPatternsDryRunStatus.PENDING)
                .sort(GitHubSecretScanningCustomPatternSort.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubOrganizationSecretScanningAlert organizationSecretScanningAlert() {
        return GitHubOrganizationSecretScanningAlertBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .locationsUrl("locations_url")
                .state(GitHubSecretScanningAlertState.OPEN)
                .resolution(GitHubSecretScanningAlertResolutionResponse.FALSE_POSITIVE)
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedBy(CommonCatalogFixtures.simpleUser())
                .secretType("secret_type")
                .secretTypeDisplayName("secret_type_display_name")
                .provider("provider")
                .providerSlug("provider_slug")
                .secret("secret")
                .repository(CommonCatalogFixtures.simpleRepository())
                .pushProtectionBypassed(true)
                .pushProtectionBypassedBy(CommonCatalogFixtures.simpleUser())
                .pushProtectionBypassedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushProtectionBypassRequestReviewer(CommonCatalogFixtures.simpleUser())
                .pushProtectionBypassRequestReviewerComment("push_protection_bypass_request_reviewer_comment")
                .pushProtectionBypassRequestComment("push_protection_bypass_request_comment")
                .pushProtectionBypassRequestHtmlUrl("push_protection_bypass_request_html_url")
                .resolutionComment("resolution_comment")
                .validity(GitHubSecretScanningAlertValidity.ACTIVE)
                .publiclyLeaked(true)
                .multiRepo(true)
                .isBase64Encoded(true)
                .firstLocationDetected(secretScanningLocationIssueTitle())
                .hasMoreLocations(true)
                .assignedTo(CommonCatalogFixtures.simpleUser())
                .closureRequestComment("closure_request_comment")
                .closureRequestReviewerComment("closure_request_reviewer_comment")
                .closureRequestReviewer(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubPublicMonitoringAlert publicMonitoringAlert() {
        return GitHubPublicMonitoringAlertBuilder.builder()
                .number(1)
                .url("url")
                .secretType("secret_type")
                .secretTypeDisplayName("secret_type_display_name")
                .validity(GitHubPublicMonitoringAlertValidity.ACTIVE)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state(GitHubSecretScanningAlertState.OPEN)
                .resolution(GitHubPublicMonitoringAlertResolution.DISMISSED)
                .resolvedBy(CommonCatalogFixtures.simpleUser())
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolutionComment("resolution_comment")
                .secret("secret")
                .repository(CommonCatalogFixtures.publicMonitoringRepository())
                .gist(CommonCatalogFixtures.publicMonitoringAlertGistReference())
                .attribution(publicMonitoringAlertAttribution())
                .build();
    }

    public static GitHubPublicMonitoringAlertAttribution publicMonitoringAlertAttribution() {
        return GitHubPublicMonitoringAlertAttributionBuilder.builder()
                .secretAuthor(CommonCatalogFixtures.publicMonitoringSecretAuthor())
                .committerEmail("committer_email")
                .method(GitHubPublicMonitoringAlertAttributionMethod.MEMBER_ACTIVITY)
                .commit(publicMonitoringAlertLocation())
                .wikiCommit(publicMonitoringAlertLocation())
                .issueTitle(publicMonitoringAlertLocation())
                .issueBody(publicMonitoringAlertLocation())
                .issueComment(publicMonitoringAlertLocation())
                .pullRequestTitle(publicMonitoringAlertLocation())
                .pullRequestBody(publicMonitoringAlertLocation())
                .pullRequestComment(publicMonitoringAlertLocation())
                .pullRequestReviewComment(publicMonitoringAlertLocation())
                .pullRequestReview(publicMonitoringAlertLocation())
                .pullRequestTimelineComment(publicMonitoringAlertLocation())
                .discussionTitle(publicMonitoringAlertLocation())
                .discussionBody(publicMonitoringAlertLocation())
                .discussionComment(publicMonitoringAlertLocation())
                .commitMetadata(publicMonitoringAlertLocation())
                .commitComment(publicMonitoringAlertLocation())
                .actionsLog(publicMonitoringAlertLocation())
                .gistBlob(publicMonitoringAlertLocation())
                .build();
    }

    public static GitHubPublicMonitoringAlertLocation publicMonitoringAlertLocation() {
        return GitHubPublicMonitoringAlertLocationBuilder.builder()
                .path("path")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("blob_sha")
                .commitSha("commit_sha")
                .htmlUrl("html_url")
                .contentNumber(1)
                .contentId(3_000_000_000L)
                .build();
    }

    public static GitHubReviewBypassRequestPayload reviewBypassRequestPayload() {
        return GitHubReviewBypassRequestPayloadBuilder.builder()
                .status(GitHubReviewBypassRequestStatus.APPROVE)
                .message("message")
                .build();
    }

    public static GitHubReviewBypassRequestResult reviewBypassRequestResult() {
        return GitHubReviewBypassRequestResultBuilder.builder()
                .bypassReviewId(3_000_000_000L)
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

    public static GitHubSecretScanningAlert secretScanningAlert() {
        return GitHubSecretScanningAlertBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .locationsUrl("locations_url")
                .state(GitHubSecretScanningAlertState.OPEN)
                .resolution(GitHubSecretScanningAlertResolutionResponse.FALSE_POSITIVE)
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedBy(CommonCatalogFixtures.simpleUser())
                .resolutionComment("resolution_comment")
                .secretType("secret_type")
                .secretTypeDisplayName("secret_type_display_name")
                .provider("provider")
                .providerSlug("provider_slug")
                .secret("secret")
                .pushProtectionBypassed(true)
                .pushProtectionBypassedBy(CommonCatalogFixtures.simpleUser())
                .pushProtectionBypassedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushProtectionBypassRequestReviewer(CommonCatalogFixtures.simpleUser())
                .pushProtectionBypassRequestReviewerComment("push_protection_bypass_request_reviewer_comment")
                .pushProtectionBypassRequestComment("push_protection_bypass_request_comment")
                .pushProtectionBypassRequestHtmlUrl("push_protection_bypass_request_html_url")
                .validity(GitHubSecretScanningAlertValidity.ACTIVE)
                .publiclyLeaked(true)
                .multiRepo(true)
                .isBase64Encoded(true)
                .firstLocationDetected(secretScanningLocationIssueTitle())
                .hasMoreLocations(true)
                .assignedTo(CommonCatalogFixtures.simpleUser())
                .closureRequestComment("closure_request_comment")
                .closureRequestReviewerComment("closure_request_reviewer_comment")
                .closureRequestReviewer(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubSecretScanningAlertMetadata secretScanningAlertMetadata() {
        return GitHubSecretScanningAlertMetadataBuilder.builder()
                .key("key")
                .value("value")
                .build();
    }

    public static GitHubSecretScanningAlertWithMetadata secretScanningAlertWithMetadata() {
        return GitHubSecretScanningAlertWithMetadataBuilder.builder()
                .number(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .htmlUrl("html_url")
                .locationsUrl("locations_url")
                .state(GitHubSecretScanningAlertState.OPEN)
                .resolution(GitHubSecretScanningAlertResolutionResponse.FALSE_POSITIVE)
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .resolvedBy(CommonCatalogFixtures.simpleUser())
                .resolutionComment("resolution_comment")
                .secretType("secret_type")
                .secretTypeDisplayName("secret_type_display_name")
                .provider("provider")
                .providerSlug("provider_slug")
                .secret("secret")
                .pushProtectionBypassed(true)
                .pushProtectionBypassedBy(CommonCatalogFixtures.simpleUser())
                .pushProtectionBypassedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushProtectionBypassRequestReviewer(CommonCatalogFixtures.simpleUser())
                .pushProtectionBypassRequestReviewerComment("push_protection_bypass_request_reviewer_comment")
                .pushProtectionBypassRequestComment("push_protection_bypass_request_comment")
                .pushProtectionBypassRequestHtmlUrl("push_protection_bypass_request_html_url")
                .validity(GitHubSecretScanningAlertValidity.ACTIVE)
                .publiclyLeaked(true)
                .multiRepo(true)
                .isBase64Encoded(true)
                .firstLocationDetected(secretScanningLocationIssueTitle())
                .hasMoreLocations(true)
                .assignedTo(CommonCatalogFixtures.simpleUser())
                .closureRequestComment("closure_request_comment")
                .closureRequestReviewerComment("closure_request_reviewer_comment")
                .closureRequestReviewer(CommonCatalogFixtures.simpleUser())
                .metadata(List.of(secretScanningAlertMetadata()))
                .build();
    }

    public static GitHubSecretScanningBypassRequest secretScanningBypassRequest() {
        return GitHubSecretScanningBypassRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .repository(secretScanningBypassRequestRepository())
                .organization(secretScanningBypassRequestOrganization())
                .requester(secretScanningBypassRequestRequester())
                .requestType("request_type")
                .data(List.of(secretScanningBypassRequestData()))
                .resourceIdentifier("2VQXEauseN3fWZS5NNH6SLQP3di")
                .status(GitHubSecretScanningBypassRequestStatus.PENDING)
                .requesterComment("requester_comment")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .responses(List.of(CommonCatalogFixtures.bypassResponse()))
                .url("https://api.github.com/repos/octo-org/smile/bypass-requests/secret-scanning/42")
                .htmlUrl("https://github.com/octo-org/smile/secret_scanning/exemptions/42")
                .build();
    }

    public static GitHubSecretScanningBypassRequestData secretScanningBypassRequestData() {
        return GitHubSecretScanningBypassRequestDataBuilder.builder()
                .secretType("secret_type")
                .locations(List.of(secretScanningBypassRequestDataLocation()))
                .build();
    }

    public static GitHubSecretScanningBypassRequestDataLocation secretScanningBypassRequestDataLocation() {
        return GitHubSecretScanningBypassRequestDataLocationBuilder.builder()
                .branch("branch")
                .commit("commit")
                .path("path")
                .build();
    }

    public static GitHubSecretScanningBypassRequestOrganization secretScanningBypassRequestOrganization() {
        return GitHubSecretScanningBypassRequestOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubSecretScanningBypassRequestRepository secretScanningBypassRequestRepository() {
        return GitHubSecretScanningBypassRequestRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubSecretScanningBypassRequestRequester secretScanningBypassRequestRequester() {
        return GitHubSecretScanningBypassRequestRequesterBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubSecretScanningCustomPattern secretScanningCustomPattern() {
        return GitHubSecretScanningCustomPatternBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .pattern("pattern")
                .slug("slug")
                .state(GitHubSecretScanningCustomPatternState.PUBLISHED)
                .pushProtectionEnabled(true)
                .startDelimiter("start_delimiter")
                .endDelimiter("end_delimiter")
                .mustMatch(List.of("must_match"))
                .mustNotMatch(List.of("must_not_match"))
                .customPatternVersion("custom_pattern_version")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubSecretScanningCustomPatternBackfillScan secretScanningCustomPatternBackfillScan() {
        return GitHubSecretScanningCustomPatternBackfillScanBuilder.builder()
                .type("type")
                .status("status")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .patternName("pattern_name")
                .patternScope("pattern_scope")
                .build();
    }

    public static GitHubSecretScanningCustomPatternBulkDryRunStatus secretScanningCustomPatternBulkDryRunStatus() {
        return GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder.builder()
                .dryRunId(3_000_000_000L)
                .status(GitHubSecretScanningCustomPatternBulkDryRunStatusStatus.PENDING)
                .totalRepos(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .patterns(List.of(secretScanningCustomPatternDryRunResult()))
                .build();
    }

    public static GitHubSecretScanningCustomPatternDryRunResult secretScanningCustomPatternDryRunResult() {
        return GitHubSecretScanningCustomPatternDryRunResultBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .customPatternVersion("custom_pattern_version")
                .status(GitHubSecretScanningCustomPatternDryRunResultStatus.PENDING)
                .matchCount(1)
                .reason("reason")
                .build();
    }

    public static GitHubSecretScanningCustomPatternSetting secretScanningCustomPatternSetting() {
        return GitHubSecretScanningCustomPatternSettingBuilder.builder()
                .tokenType("token_type")
                .customPatternVersion(OptionalNull.of("custom_pattern_version"))
                .pushProtectionSetting(GitHubSecretScanningCustomPatternPushProtectionSetting.DISABLED)
                .build();
    }

    public static GitHubSecretScanningCustomPatternToCreate secretScanningCustomPatternToCreate() {
        return GitHubSecretScanningCustomPatternToCreateBuilder.builder()
                .name("name")
                .pattern("pattern")
                .startDelimiter("start_delimiter")
                .endDelimiter("end_delimiter")
                .mustMatch(List.of("must_match"))
                .mustNotMatch(List.of("must_not_match"))
                .build();
    }

    public static GitHubSecretScanningCustomPatternToDelete secretScanningCustomPatternToDelete() {
        return GitHubSecretScanningCustomPatternToDeleteBuilder.builder()
                .patternId(3_000_000_000L)
                .customPatternVersion(OptionalNull.of("custom_pattern_version"))
                .build();
    }

    public static GitHubSecretScanningCustomPatternToDryRun secretScanningCustomPatternToDryRun() {
        return GitHubSecretScanningCustomPatternToDryRunBuilder.builder()
                .patternId(3_000_000_000L)
                .customPatternVersion(OptionalNull.of("custom_pattern_version"))
                .build();
    }

    public static GitHubSecretScanningCustomPatternValidationError secretScanningCustomPatternValidationError() {
        return GitHubSecretScanningCustomPatternValidationErrorBuilder.builder()
                .code(GitHubSecretScanningCustomPatternValidationErrorCode.INVALID)
                .message("message")
                .build();
    }

    public static GitHubSecretScanningCustomPatternWithDryRun secretScanningCustomPatternWithDryRun() {
        return GitHubSecretScanningCustomPatternWithDryRunBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .pattern("pattern")
                .slug("slug")
                .state(GitHubSecretScanningCustomPatternWithDryRunState.PUBLISHED)
                .pushProtectionEnabled(true)
                .startDelimiter("start_delimiter")
                .endDelimiter("end_delimiter")
                .mustMatch(List.of("must_match"))
                .mustNotMatch(List.of("must_not_match"))
                .customPatternVersion("custom_pattern_version")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .dryRun(secretScanningCustomPatternWithDryRunDryRun())
                .build();
    }

    public static GitHubSecretScanningCustomPatternWithDryRunDryRun secretScanningCustomPatternWithDryRunDryRun() {
        return GitHubSecretScanningCustomPatternWithDryRunDryRunBuilder.builder()
                .dryRunId(3_000_000_000L)
                .status(GitHubSecretScanningCustomPatternWithDryRunDryRunStatus.PENDING)
                .matchCount(1)
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubSecretScanningDismissalRequest secretScanningDismissalRequest() {
        return GitHubSecretScanningDismissalRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .repository(secretScanningDismissalRequestRepository())
                .organization(secretScanningDismissalRequestOrganization())
                .requester(secretScanningDismissalRequestRequester())
                .requestType("request_type")
                .data(List.of(secretScanningDismissalRequestData()))
                .resourceIdentifier("17")
                .status(GitHubSecretScanningDismissalRequestStatus.PENDING)
                .requesterComment("requester_comment")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .responses(List.of(CommonCatalogFixtures.bypassResponse()))
                .url("https://api.github.com/repos/octo-org/smile/dismissal-requests/secret-scanning/17")
                .htmlUrl("https://github.com/octo-org/smile/security/secret-scanning/17")
                .build();
    }

    public static GitHubSecretScanningDismissalRequestData secretScanningDismissalRequestData() {
        return GitHubSecretScanningDismissalRequestDataBuilder.builder()
                .secretType("secret_type")
                .alertNumber("alert_number")
                .reason(GitHubSecretScanningDismissalRequestReason.FALSE_POSITIVE)
                .build();
    }

    public static GitHubSecretScanningDismissalRequestOrganization secretScanningDismissalRequestOrganization() {
        return GitHubSecretScanningDismissalRequestOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitHubSecretScanningDismissalRequestRepository secretScanningDismissalRequestRepository() {
        return GitHubSecretScanningDismissalRequestRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubSecretScanningDismissalRequestRequester secretScanningDismissalRequestRequester() {
        return GitHubSecretScanningDismissalRequestRequesterBuilder.builder()
                .actorId(3_000_000_000L)
                .actorName("actor_name")
                .build();
    }

    public static GitHubSecretScanningLocation secretScanningLocation() {
        return GitHubSecretScanningLocationBuilder.builder()
                .type(GitHubSecretScanningLocationType.COMMIT)
                .details(secretScanningLocationCommit())
                .build();
    }

    public static GitHubSecretScanningLocationActionsLog secretScanningLocationActionsLog() {
        return GitHubSecretScanningLocationActionsLogBuilder.builder()
                .path(".github/workflows/build.yml")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .commitSha("commit_sha")
                .workflowRunId(3_000_000_000L)
                .jobId(3_000_000_000L)
                .htmlUrl("https://github.com/octocat/Hello-World/actions/runs/31745613608/job/94599319428#step:4:12")
                .build();
    }

    public static GitHubSecretScanningLocationCommit secretScanningLocationCommit() {
        return GitHubSecretScanningLocationCommitBuilder.builder()
                .path("/example/secrets.txt")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .blobUrl("blob_url")
                .commitSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .commitUrl("commit_url")
                .htmlUrl("https://github.com/octocat/Hello-World/blob/af5626b/example/secrets.txt#L1-L1")
                .build();
    }

    public static GitHubSecretScanningLocationDiscussionBody secretScanningLocationDiscussionBody() {
        return GitHubSecretScanningLocationDiscussionBodyBuilder.builder()
                .discussionBodyUrl("https://github.com/community/community/discussions/39082#discussion-4566270")
                .build();
    }

    public static GitHubSecretScanningLocationDiscussionComment secretScanningLocationDiscussionComment() {
        return GitHubSecretScanningLocationDiscussionCommentBuilder.builder()
                .discussionCommentUrl(
                        "https://github.com/community/community/discussions/39082#discussioncomment-4158232")
                .build();
    }

    public static GitHubSecretScanningLocationDiscussionTitle secretScanningLocationDiscussionTitle() {
        return GitHubSecretScanningLocationDiscussionTitleBuilder.builder()
                .discussionTitleUrl("https://github.com/community/community/discussions/39082")
                .build();
    }

    public static GitHubSecretScanningLocationIssueBody secretScanningLocationIssueBody() {
        return GitHubSecretScanningLocationIssueBodyBuilder.builder()
                .issueBodyUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1")
                .build();
    }

    public static GitHubSecretScanningLocationIssueComment secretScanningLocationIssueComment() {
        return GitHubSecretScanningLocationIssueCommentBuilder.builder()
                .issueCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments/1081119451")
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1#issuecomment-1081119451")
                .build();
    }

    public static GitHubSecretScanningLocationIssueTitle secretScanningLocationIssueTitle() {
        return GitHubSecretScanningLocationIssueTitleBuilder.builder()
                .issueTitleUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .htmlUrl("https://github.com/octocat/Hello-World/issues/1")
                .build();
    }

    public static GitHubSecretScanningLocationPullRequestBody secretScanningLocationPullRequestBody() {
        return GitHubSecretScanningLocationPullRequestBodyBuilder.builder()
                .pullRequestBodyUrl("https://api.github.com/repos/octocat/Hello-World/pulls/2846")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846")
                .build();
    }

    public static GitHubSecretScanningLocationPullRequestComment secretScanningLocationPullRequestComment() {
        return GitHubSecretScanningLocationPullRequestCommentBuilder.builder()
                .pullRequestCommentUrl("https://api.github.com/repos/octocat/Hello-World/issues/comments/1081119451")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#issuecomment-1081119451")
                .build();
    }

    public static GitHubSecretScanningLocationPullRequestReview secretScanningLocationPullRequestReview() {
        return GitHubSecretScanningLocationPullRequestReviewBuilder.builder()
                .pullRequestReviewUrl("https://api.github.com/repos/octocat/Hello-World/pulls/2846/reviews/80")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#pullrequestreview-80")
                .build();
    }

    public static GitHubSecretScanningLocationPullRequestReviewComment
            secretScanningLocationPullRequestReviewComment() {
        return GitHubSecretScanningLocationPullRequestReviewCommentBuilder.builder()
                .pullRequestReviewCommentUrl("https://api.github.com/repos/octocat/Hello-World/pulls/comments/12")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846#discussion_r12")
                .build();
    }

    public static GitHubSecretScanningLocationPullRequestTitle secretScanningLocationPullRequestTitle() {
        return GitHubSecretScanningLocationPullRequestTitleBuilder.builder()
                .pullRequestTitleUrl("https://api.github.com/repos/octocat/Hello-World/pulls/2846")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/2846")
                .build();
    }

    public static GitHubSecretScanningLocationWikiCommit secretScanningLocationWikiCommit() {
        return GitHubSecretScanningLocationWikiCommitBuilder.builder()
                .path("/example/Home.md")
                .startLine(1)
                .endLine(1)
                .startColumn(1)
                .endColumn(1)
                .blobSha("af5626b4a114abcb82d63db7c8082c3c4756e51b")
                .pageUrl("https://github.com/octocat/Hello-World/wiki/Home/302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .commitSha("302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .commitUrl(
                        "https://github.com/octocat/Hello-World/wiki/_compare/302c0b7e200761c9dd9b57e57db540ee0b4293a5")
                .build();
    }

    public static GitHubSecretScanningPatternConfiguration secretScanningPatternConfiguration() {
        return GitHubSecretScanningPatternConfigurationBuilder.builder()
                .patternConfigVersion("pattern_config_version")
                .providerPatternOverrides(List.of(secretScanningPatternOverride()))
                .customPatternOverrides(List.of(secretScanningPatternOverride()))
                .build();
    }

    public static GitHubSecretScanningPatternOverride secretScanningPatternOverride() {
        return GitHubSecretScanningPatternOverrideBuilder.builder()
                .tokenType("token_type")
                .customPatternVersion("custom_pattern_version")
                .slug("slug")
                .displayName("display_name")
                .alertTotal(1)
                .alertTotalPercentage(1)
                .falsePositives(1)
                .falsePositiveRate(1)
                .bypassRate(1)
                .defaultSetting(GitHubSecretScanningCustomPatternPushProtectionSetting.NOT_SET)
                .enterpriseSetting(GitHubSecretScanningPatternPushProtectionSetting.NOT_SET)
                .setting(GitHubSecretScanningPatternPushProtectionSetting.NOT_SET)
                .build();
    }

    public static GitHubSecretScanningProviderPatternSetting secretScanningProviderPatternSetting() {
        return GitHubSecretScanningProviderPatternSettingBuilder.builder()
                .tokenType("token_type")
                .pushProtectionSetting(GitHubSecretScanningPatternPushProtectionSetting.NOT_SET)
                .build();
    }

    public static GitHubSecretScanningPushProtectionBypass secretScanningPushProtectionBypass() {
        return GitHubSecretScanningPushProtectionBypassBuilder.builder()
                .reason(GitHubSecretScanningPushProtectionBypassReason.FALSE_POSITIVE)
                .expireAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenType("token_type")
                .build();
    }

    public static GitHubSecretScanningScan secretScanningScan() {
        return GitHubSecretScanningScanBuilder.builder()
                .type("type")
                .status("status")
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubSecretScanningScanHistory secretScanningScanHistory() {
        return GitHubSecretScanningScanHistoryBuilder.builder()
                .incrementalScans(List.of(secretScanningScan()))
                .patternUpdateScans(List.of(secretScanningScan()))
                .backfillScans(List.of(secretScanningScan()))
                .customPatternBackfillScans(List.of(secretScanningCustomPatternBackfillScan()))
                .genericSecretsBackfillScans(List.of(secretScanningScan()))
                .build();
    }

    public static GitHubUpdateEnterprisePatternConfigsCustomPatternSetting
            updateEnterprisePatternConfigsCustomPatternSetting() {
        return GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder.builder()
                .tokenType("token_type")
                .customPatternVersion(OptionalNull.of("custom_pattern_version"))
                .pushProtectionSetting(GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting.DISABLED)
                .build();
    }

    public static GitHubUpdateEnterprisePatternConfigsPayload updateEnterprisePatternConfigsPayload() {
        return GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder()
                .patternConfigVersion(OptionalNull.of("pattern_config_version"))
                .providerPatternSettings(List.of(updateEnterprisePatternConfigsProviderPatternSetting()))
                .customPatternSettings(List.of(updateEnterprisePatternConfigsCustomPatternSetting()))
                .build();
    }

    public static GitHubUpdateEnterprisePatternConfigsProviderPatternSetting
            updateEnterprisePatternConfigsProviderPatternSetting() {
        return GitHubUpdateEnterprisePatternConfigsProviderPatternSettingBuilder.builder()
                .tokenType("token_type")
                .pushProtectionSetting(GitHubUpdateEnterprisePatternConfigsPushProtectionSetting.NOT_SET)
                .build();
    }

    public static GitHubUpdateEnterprisePatternConfigsResult updateEnterprisePatternConfigsResult() {
        return GitHubUpdateEnterprisePatternConfigsResultBuilder.builder()
                .patternConfigVersion("pattern_config_version")
                .build();
    }

    public static GitHubUpdatePublicMonitoringAlertForEnterprisePayload
            updatePublicMonitoringAlertForEnterprisePayload() {
        return GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder()
                .state(GitHubSecretScanningAlertState.OPEN)
                .resolution(OptionalNull.of(GitHubUpdatePublicMonitoringAlertForEnterpriseResolution.DISMISSED))
                .resolutionComment(OptionalNull.of("resolution_comment"))
                .build();
    }

    public static GitHubUpdateSecretScanningAlertPayload updateSecretScanningAlertPayload() {
        return GitHubUpdateSecretScanningAlertPayloadBuilder.builder()
                .state(GitHubSecretScanningAlertState.OPEN)
                .resolution(OptionalNull.of(GitHubSecretScanningAlertResolution.FALSE_POSITIVE))
                .resolutionComment(OptionalNull.of("resolution_comment"))
                .build();
    }

    public static GitHubUpdateSecretScanningCustomPatternPayload updateSecretScanningCustomPatternPayload() {
        return GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder()
                .pattern("pattern")
                .customPatternVersion(OptionalNull.of("custom_pattern_version"))
                .build();
    }

    public static GitHubUpdateSecretScanningPatternConfigsPayload updateSecretScanningPatternConfigsPayload() {
        return GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder()
                .patternConfigVersion(OptionalNull.of("pattern_config_version"))
                .providerPatternSettings(List.of(secretScanningProviderPatternSetting()))
                .customPatternSettings(List.of(secretScanningCustomPatternSetting()))
                .build();
    }

    public static GitHubUpdateSecretScanningPatternConfigsResult updateSecretScanningPatternConfigsResult() {
        return GitHubUpdateSecretScanningPatternConfigsResultBuilder.builder()
                .patternConfigVersion("pattern_config_version")
                .build();
    }
}
