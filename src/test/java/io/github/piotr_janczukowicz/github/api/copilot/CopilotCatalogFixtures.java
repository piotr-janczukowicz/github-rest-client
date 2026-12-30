package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class CopilotCatalogFixtures {

    private CopilotCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddCopilotSeatsForEnterpriseTeamsPayload addCopilotSeatsForEnterpriseTeamsPayload() {
        return GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder.builder()
                .selectedEnterpriseTeams(List.of("selected_enterprise_team"))
                .build();
    }

    public static GitHubAddCopilotSeatsForEnterpriseTeamsResponse addCopilotSeatsForEnterpriseTeamsResponse() {
        return GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder.builder()
                .seatsCreated(1)
                .build();
    }

    public static GitHubAddCopilotSeatsForEnterpriseUsersPayload addCopilotSeatsForEnterpriseUsersPayload() {
        return GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder.builder()
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubAddCopilotSeatsForEnterpriseUsersResponse addCopilotSeatsForEnterpriseUsersResponse() {
        return GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder.builder()
                .seatsCreated(1)
                .build();
    }

    public static GitHubAddCopilotSeatsForTeamsPayload addCopilotSeatsForTeamsPayload() {
        return GitHubAddCopilotSeatsForTeamsPayloadBuilder.builder()
                .selectedTeams(List.of("selected_team"))
                .build();
    }

    public static GitHubAddCopilotSeatsForTeamsResponse addCopilotSeatsForTeamsResponse() {
        return GitHubAddCopilotSeatsForTeamsResponseBuilder.builder()
                .seatsCreated(1)
                .build();
    }

    public static GitHubAddCopilotSeatsForUsersPayload addCopilotSeatsForUsersPayload() {
        return GitHubAddCopilotSeatsForUsersPayloadBuilder.builder()
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubAddCopilotSeatsForUsersResponse addCopilotSeatsForUsersResponse() {
        return GitHubAddCopilotSeatsForUsersResponseBuilder.builder()
                .seatsCreated(1)
                .build();
    }

    public static GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload
            addOrganizationsToEnterpriseCodingAgentPolicyPayload() {
        return GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder.builder()
                .organizations(List.of("organization"))
                .customProperties(List.of(codingAgentCustomProperty()))
                .build();
    }

    public static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty
            addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty() {
        return GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder()
                .propertyName("property_name")
                .values(List.of("value"))
                .build();
    }

    public static GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload
            addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload() {
        return GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder()
                .organizations(List.of("organization"))
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse
            cancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse() {
        return GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload
            cancelCopilotSeatAssignmentForEnterpriseTeamsPayload() {
        return GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder.builder()
                .selectedEnterpriseTeams(List.of("selected_enterprise_team"))
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse
            cancelCopilotSeatAssignmentForEnterpriseTeamsResponse() {
        return GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder.builder()
                .seatsCancelled(1)
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload
            cancelCopilotSeatAssignmentForEnterpriseUsersPayload() {
        return GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder.builder()
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse
            cancelCopilotSeatAssignmentForEnterpriseUsersResponse() {
        return GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder.builder()
                .seatsCancelled(1)
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForTeamsPayload cancelCopilotSeatAssignmentForTeamsPayload() {
        return GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder.builder()
                .selectedTeams(List.of("selected_team"))
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForTeamsResponse cancelCopilotSeatAssignmentForTeamsResponse() {
        return GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder.builder()
                .seatsCancelled(1)
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForUsersPayload cancelCopilotSeatAssignmentForUsersPayload() {
        return GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder.builder()
                .selectedUsernames(List.of("selected_username"))
                .build();
    }

    public static GitHubCancelCopilotSeatAssignmentForUsersResponse cancelCopilotSeatAssignmentForUsersResponse() {
        return GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder.builder()
                .seatsCancelled(1)
                .build();
    }

    public static GitHubCodingAgentCustomProperty codingAgentCustomProperty() {
        return GitHubCodingAgentCustomPropertyBuilder.builder()
                .propertyName("property_name")
                .values(List.of("value"))
                .build();
    }

    public static GitHubCopilotCloudAgentEnabledTools copilotCloudAgentEnabledTools() {
        return GitHubCopilotCloudAgentEnabledToolsBuilder.builder()
                .codeql(true)
                .copilotCodeReview(true)
                .secretScanning(true)
                .dependencyVulnerabilityChecks(true)
                .build();
    }

    public static GitHubCopilotContentExclusionRuleIfAnyMatch copilotContentExclusionRuleIfAnyMatch() {
        return GitHubCopilotContentExclusionRuleIfAnyMatchBuilder.builder()
                .ifAnyMatch(List.of("ifAnyMatch"))
                .build();
    }

    public static GitHubCopilotContentExclusionRuleIfNoneMatch copilotContentExclusionRuleIfNoneMatch() {
        return GitHubCopilotContentExclusionRuleIfNoneMatchBuilder.builder()
                .ifNoneMatch(List.of("ifNoneMatch"))
                .build();
    }

    public static GitHubCopilotCustomAgent copilotCustomAgent() {
        return GitHubCopilotCustomAgentBuilder.builder()
                .name("name")
                .filePath("file_path")
                .url("url")
                .build();
    }

    public static GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch
            copilotEnterpriseContentExclusionRuleIfAnyMatch() {
        return GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder.builder()
                .ifAnyMatch(List.of("ifAnyMatch"))
                .build();
    }

    public static GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch
            copilotEnterpriseContentExclusionRuleIfNoneMatch() {
        return GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder.builder()
                .ifNoneMatch(List.of("ifNoneMatch"))
                .build();
    }

    public static GitHubCopilotEnterpriseOneDayUsageMetricsFilter copilotEnterpriseOneDayUsageMetricsFilter() {
        return GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotEnterpriseReposOneDayReportFilter copilotEnterpriseReposOneDayReportFilter() {
        return GitHubCopilotEnterpriseReposOneDayReportFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotEnterpriseUserTeamsOneDayReportFilter copilotEnterpriseUserTeamsOneDayReportFilter() {
        return GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotOrganizationDetails copilotOrganizationDetails() {
        return GitHubCopilotOrganizationDetailsBuilder.builder()
                .seatBreakdown(copilotOrganizationSeatBreakdown())
                .publicCodeSuggestions(GitHubCopilotOrganizationPublicCodeSuggestions.ALLOW)
                .ideChat(GitHubCopilotOrganizationFeatureSetting.ENABLED)
                .platformChat(GitHubCopilotOrganizationFeatureSetting.ENABLED)
                .cli(GitHubCopilotOrganizationFeatureSetting.ENABLED)
                .seatManagementSetting(GitHubCopilotOrganizationSeatManagementSetting.ASSIGN_ALL)
                .planType(GitHubCopilotOrganizationPlanType.BUSINESS)
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubCopilotOrganizationOneDayUsageMetricsFilter copilotOrganizationOneDayUsageMetricsFilter() {
        return GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotOrganizationReposOneDayReportFilter copilotOrganizationReposOneDayReportFilter() {
        return GitHubCopilotOrganizationReposOneDayReportFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotOrganizationSeatBreakdown copilotOrganizationSeatBreakdown() {
        return GitHubCopilotOrganizationSeatBreakdownBuilder.builder()
                .total(1)
                .addedThisCycle(1)
                .pendingCancellation(1)
                .pendingInvitation(1)
                .activeThisCycle(1)
                .inactiveThisCycle(1)
                .build();
    }

    public static GitHubCopilotOrganizationUserTeamsOneDayReportFilter
            copilotOrganizationUserTeamsOneDayReportFilter() {
        return GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter
            copilotOrganizationUsersOneDayUsageMetricsFilter() {
        return GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotSeatDetails copilotSeatDetails() {
        return GitHubCopilotSeatDetailsBuilder.builder()
                .assignee(CommonCatalogFixtures.simpleUser())
                .organization(CommonCatalogFixtures.organizationSimple())
                .assigningTeam(CommonCatalogFixtures.team())
                .pendingCancellationDate(LocalDate.parse("2026-01-01"))
                .lastActivityAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityEditor("last_activity_editor")
                .lastAuthenticatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .planType(GitHubCopilotSeatPlanType.BUSINESS)
                .build();
    }

    public static GitHubCopilotUsageMetrics1DayReport copilotUsageMetrics1DayReport() {
        return GitHubCopilotUsageMetrics1DayReportBuilder.builder()
                .downloadLinks(List.of("download_link"))
                .reportDay(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotUsageMetrics28DayReport copilotUsageMetrics28DayReport() {
        return GitHubCopilotUsageMetrics28DayReportBuilder.builder()
                .downloadLinks(List.of("download_link"))
                .reportStartDay(LocalDate.parse("2026-01-01"))
                .reportEndDay(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCopilotUsersOneDayUsageMetricsFilter copilotUsersOneDayUsageMetricsFilter() {
        return GitHubCopilotUsersOneDayUsageMetricsFilterBuilder.builder()
                .day(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubEnterpriseCopilotCodeReviewPolicy enterpriseCopilotCodeReviewPolicy() {
        return GitHubEnterpriseCopilotCodeReviewPolicyBuilder.builder()
                .policyState(GitHubEnterpriseCopilotCodeReviewPolicyPolicyState.ENABLED_FOR_ALL_ORGANIZATIONS)
                .build();
    }

    public static GitHubGetCopilotCloudAgentConfigurationResponse getCopilotCloudAgentConfigurationResponse() {
        return GitHubGetCopilotCloudAgentConfigurationResponseBuilder.builder()
                .mcpConfiguration(Map.of("key", "value"))
                .enabledTools(copilotCloudAgentEnabledTools())
                .requireActionsWorkflowApproval(true)
                .isFirewallEnabled(true)
                .isFirewallRecommendedAllowlistEnabled(true)
                .customAllowlist(List.of("custom_allowlist"))
                .isAutomationsEnabled(true)
                .requireWriteAccessForAutomationTriggers(true)
                .build();
    }

    public static GitHubGetCopilotCodingAgentPermissionsOrganizationResponse
            getCopilotCodingAgentPermissionsOrganizationResponse() {
        return GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder.builder()
                .enabledRepositories(GitHubCopilotCodingAgentEnabledRepositories.ALL)
                .selectedRepositoriesUrl("selected_repositories_url")
                .build();
    }

    public static GitHubGetCopilotCustomAgentsForEnterpriseResponse getCopilotCustomAgentsForEnterpriseResponse() {
        return GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder.builder()
                .customAgents(List.of(copilotCustomAgent()))
                .build();
    }

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse
            getCopilotCustomAgentsSourceForEnterpriseResponse() {
        return GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder.builder()
                .organization(getCopilotCustomAgentsSourceForEnterpriseResponseOrganization())
                .repository(getCopilotCustomAgentsSourceForEnterpriseResponseRepository())
                .build();
    }

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization
            getCopilotCustomAgentsSourceForEnterpriseResponseOrganization() {
        return GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .build();
    }

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository
            getCopilotCustomAgentsSourceForEnterpriseResponseRepository() {
        return GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubGetCopilotSeatDetailsForEnterpriseUserResponse
            getCopilotSeatDetailsForEnterpriseUserResponse() {
        return GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder.builder()
                .totalSeats(1)
                .seats(List.of(copilotSeatDetails()))
                .build();
    }

    public static GitHubGetCopilotTeamCustomizationsPluginAssignment getCopilotTeamCustomizationsPluginAssignment() {
        return GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder.builder()
                .state(GitHubGetCopilotTeamCustomizationsPluginAssignmentState.DEFAULT_ENABLED)
                .build();
    }

    public static GitHubGetCopilotTeamCustomizationsResponse getCopilotTeamCustomizationsResponse() {
        return GitHubGetCopilotTeamCustomizationsResponseBuilder.builder()
                .pluginAssignments(Map.of("key", getCopilotTeamCustomizationsPluginAssignment()))
                .extraKnownMarketplaces(Map.of("key", Map.of("key", "value")))
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubGetOrganizationFeaturePoliciesResponse getOrganizationFeaturePoliciesResponse() {
        return GitHubGetOrganizationFeaturePoliciesResponseBuilder.builder()
                .defaultAvailability(getOrganizationFeaturePoliciesResponseDefaultAvailability())
                .build();
    }

    public static GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability
            getOrganizationFeaturePoliciesResponseDefaultAvailability() {
        return GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubGetOrganizationModelPoliciesResponse getOrganizationModelPoliciesResponse() {
        return GitHubGetOrganizationModelPoliciesResponseBuilder.builder()
                .defaultAvailability(getOrganizationModelPoliciesResponseDefaultAvailability())
                .models(List.of(getOrganizationModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubGetOrganizationModelPoliciesResponseDefaultAvailability
            getOrganizationModelPoliciesResponseDefaultAvailability() {
        return GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubGetOrganizationModelPoliciesResponseModel getOrganizationModelPoliciesResponseModel() {
        return GitHubGetOrganizationModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubGetOrganizationModelPoliciesResponseModelPolicyState.ENABLED)
                .build();
    }

    public static GitHubGetUsageRecordsFilter getUsageRecordsFilter() {
        return GitHubGetUsageRecordsFilterBuilder.builder()
                .phrase("phrase")
                .order(GitHubGetUsageRecordsSortOrder.DESC)
                .build();
    }

    public static GitHubGetUsageRecordsItem getUsageRecordsItem() {
        return GitHubGetUsageRecordsItemBuilder.builder()
                .type("type")
                .userId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .githubRequestId("github_request_id")
                .endpoint("endpoint")
                .body("body")
                .timestamp(Instant.ofEpochMilli(1767225600000L))
                .eventId("event_id")
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse
            listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse() {
        return GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder.builder()
                .totalCount(1)
                .repositories(List.of(CommonCatalogFixtures.minimalRepository()))
                .build();
    }

    public static GitHubListCopilotSeatsForEnterpriseResponse listCopilotSeatsForEnterpriseResponse() {
        return GitHubListCopilotSeatsForEnterpriseResponseBuilder.builder()
                .totalSeats(1)
                .seats(List.of(copilotSeatDetails()))
                .build();
    }

    public static GitHubListCopilotSeatsResponse listCopilotSeatsResponse() {
        return GitHubListCopilotSeatsResponseBuilder.builder()
                .totalSeats(1)
                .seats(List.of(copilotSeatDetails()))
                .build();
    }

    public static GitHubOrganizationCopilotCodeReviewPolicy organizationCopilotCodeReviewPolicy() {
        return GitHubOrganizationCopilotCodeReviewPolicyBuilder.builder()
                .configuredState(GitHubOrganizationCopilotCodeReviewPolicyConfiguredState.ENABLED)
                .effectiveState(GitHubOrganizationCopilotCodeReviewPolicyEffectiveState.ENABLED)
                .editable(true)
                .managedBy(GitHubOrganizationCopilotCodeReviewPolicyManagedBy.ENTERPRISE)
                .build();
    }

    public static GitHubOrganizationCopilotCodeReviewRunner organizationCopilotCodeReviewRunner() {
        return GitHubOrganizationCopilotCodeReviewRunnerBuilder.builder()
                .runnerType(GitHubOrganizationCopilotCodeReviewRunnerRunnerType.STANDARD)
                .runnerLabels(List.of("runner_label"))
                .runnerGroupName("runner_group_name")
                .allowRepositoryCustomization(true)
                .configuredBy(GitHubOrganizationCopilotCodeReviewRunnerConfiguredBy.CODE_REVIEW)
                .build();
    }

    public static GitHubOrganizationCopilotCodeReviewSettings organizationCopilotCodeReviewSettings() {
        return GitHubOrganizationCopilotCodeReviewSettingsBuilder.builder()
                .defaultReviewEffort(organizationCopilotCodeReviewSettingsDefaultReviewEffort())
                .availableReviewEfforts(List.of("available_review_effort"))
                .build();
    }

    public static GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort
            organizationCopilotCodeReviewSettingsDefaultReviewEffort() {
        return GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder.builder()
                .configured("configured")
                .effective("effective")
                .githubDefault("github_default")
                .editable(true)
                .managedBy(GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy.ENTERPRISE)
                .build();
    }

    public static GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload
            removeOrganizationsFromEnterpriseCodingAgentPolicyPayload() {
        return GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder.builder()
                .organizations(List.of("organization"))
                .customProperties(List.of(codingAgentCustomProperty()))
                .build();
    }

    public static GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty
            removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty() {
        return GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder()
                .propertyName("property_name")
                .values(List.of("value"))
                .build();
    }

    public static GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload
            removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload() {
        return GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder()
                .organizations(List.of("organization"))
                .build();
    }

    public static GitHubRepositoryCopilotCodeReviewSettings repositoryCopilotCodeReviewSettings() {
        return GitHubRepositoryCopilotCodeReviewSettingsBuilder.builder()
                .reviewEffort(repositoryCopilotCodeReviewSettingsReviewEffort())
                .availableReviewEfforts(List.of("available_review_effort"))
                .severityFilter(GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter.NO_FILTER)
                .customInstructionsEnabled(true)
                .mcpEnabled(true)
                .crossRepoContextEnabled(true)
                .build();
    }

    public static GitHubRepositoryCopilotCodeReviewSettingsReviewEffort
            repositoryCopilotCodeReviewSettingsReviewEffort() {
        return GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder.builder()
                .configured("configured")
                .effective("effective")
                .build();
    }

    public static GitHubSetCopilotCodingAgentPermissionsOrganizationPayload
            setCopilotCodingAgentPermissionsOrganizationPayload() {
        return GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder.builder()
                .enabledRepositories(GitHubCopilotCodingAgentEnabledRepositories.ALL)
                .build();
    }

    public static GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload
            setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload() {
        return GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder.builder()
                .selectedRepositoryIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitHubSetCopilotContentExclusionForEnterpriseResponse
            setCopilotContentExclusionForEnterpriseResponse() {
        return GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubSetCopilotContentExclusionForOrganizationResponse
            setCopilotContentExclusionForOrganizationResponse() {
        return GitHubSetCopilotContentExclusionForOrganizationResponseBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterprisePayload
            setCopilotCustomAgentsSourceForEnterprisePayload() {
        return GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder.builder()
                .organizationId(3_000_000_000L)
                .createRuleset(true)
                .build();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse
            setCopilotCustomAgentsSourceForEnterpriseResponse() {
        return GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder.builder()
                .organization(setCopilotCustomAgentsSourceForEnterpriseResponseOrganization())
                .repository(setCopilotCustomAgentsSourceForEnterpriseResponseRepository())
                .ruleset(setCopilotCustomAgentsSourceForEnterpriseResponseRuleset())
                .build();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization
            setCopilotCustomAgentsSourceForEnterpriseResponseOrganization() {
        return GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .avatarUrl("avatar_url")
                .build();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository
            setCopilotCustomAgentsSourceForEnterpriseResponseRepository() {
        return GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullName("full_name")
                .build();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset
            setCopilotCustomAgentsSourceForEnterpriseResponseRuleset() {
        return GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .enforcement("enforcement")
                .build();
    }

    public static GitHubSetCopilotTeamCustomizationsPayload setCopilotTeamCustomizationsPayload() {
        return GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder()
                .pluginAssignments(Map.of("key", setCopilotTeamCustomizationsPluginAssignment()))
                .extraKnownMarketplaces(Map.of("key", Map.of("key", "value")))
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubSetCopilotTeamCustomizationsPluginAssignment setCopilotTeamCustomizationsPluginAssignment() {
        return GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder.builder()
                .state(GitHubSetCopilotTeamCustomizationsPluginAssignmentState.DEFAULT_ENABLED)
                .build();
    }

    public static GitHubSetCopilotTeamCustomizationsResponse setCopilotTeamCustomizationsResponse() {
        return GitHubSetCopilotTeamCustomizationsResponseBuilder.builder()
                .pluginAssignments(Map.of("key", setCopilotTeamCustomizationsResponsePluginAssignment()))
                .extraKnownMarketplaces(Map.of("key", Map.of("key", "value")))
                .additionalProperties(Map.of())
                .build();
    }

    public static GitHubSetCopilotTeamCustomizationsResponsePluginAssignment
            setCopilotTeamCustomizationsResponsePluginAssignment() {
        return GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder.builder()
                .state(GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentState.DEFAULT_ENABLED)
                .build();
    }

    public static GitHubSetEnterpriseCodeReviewPolicyPayload setEnterpriseCodeReviewPolicyPayload() {
        return GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder.builder()
                .policyState(GitHubSetEnterpriseCodeReviewPolicyPolicyState.ENABLED_FOR_ALL_ORGANIZATIONS)
                .build();
    }

    public static GitHubSetEnterpriseCodingAgentPolicyPayload setEnterpriseCodingAgentPolicyPayload() {
        return GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder.builder()
                .policyState(GitHubCodingAgentPolicyState.ENABLED_FOR_ALL_ORGS)
                .build();
    }

    public static GitHubSetEnterpriseCopilotInTheCloudPolicyPayload setEnterpriseCopilotInTheCloudPolicyPayload() {
        return GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder()
                .policyState(GitHubSetEnterpriseCopilotInTheCloudPolicyState.ENABLED_FOR_ALL_ORGS)
                .build();
    }

    public static GitHubSetOrganizationCodeReviewPolicyPayload setOrganizationCodeReviewPolicyPayload() {
        return GitHubSetOrganizationCodeReviewPolicyPayloadBuilder.builder()
                .state(GitHubSetOrganizationCodeReviewPolicyState.ENABLED)
                .build();
    }

    public static GitHubSetOrganizationCodeReviewRunnerPayload setOrganizationCodeReviewRunnerPayload() {
        return GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder()
                .runnerType(GitHubSetOrganizationCodeReviewRunnerRunnerType.STANDARD)
                .runnerLabels(OptionalNull.of(List.of("runner_label")))
                .runnerGroupName(OptionalNull.of("runner_group_name"))
                .allowRepositoryCustomization(true)
                .build();
    }

    public static GitHubUpdateOrganizationCodeReviewSettingsPayload updateOrganizationCodeReviewSettingsPayload() {
        return GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder.builder()
                .defaultReviewEffort("default_review_effort")
                .build();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability
            updateOrganizationFeaturePoliciesDefaultAvailability() {
        return GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesPayload updateOrganizationFeaturePoliciesPayload() {
        return GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder.builder()
                .defaultAvailability(updateOrganizationFeaturePoliciesDefaultAvailability())
                .build();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesResponse updateOrganizationFeaturePoliciesResponse() {
        return GitHubUpdateOrganizationFeaturePoliciesResponseBuilder.builder()
                .defaultAvailability(updateOrganizationFeaturePoliciesResponseDefaultAvailability())
                .build();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability
            updateOrganizationFeaturePoliciesResponseDefaultAvailability() {
        return GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubUpdateOrganizationModelPoliciesDefaultAvailability
            updateOrganizationModelPoliciesDefaultAvailability() {
        return GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateOrganizationModelPoliciesModel updateOrganizationModelPoliciesModel() {
        return GitHubUpdateOrganizationModelPoliciesModelBuilder.builder()
                .modelName("model_name")
                .policyState(GitHubUpdateOrganizationModelPoliciesModelPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateOrganizationModelPoliciesPayload updateOrganizationModelPoliciesPayload() {
        return GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder()
                .defaultAvailability(updateOrganizationModelPoliciesDefaultAvailability())
                .build();
    }

    public static GitHubUpdateOrganizationModelPoliciesResponse updateOrganizationModelPoliciesResponse() {
        return GitHubUpdateOrganizationModelPoliciesResponseBuilder.builder()
                .defaultAvailability(updateOrganizationModelPoliciesResponseDefaultAvailability())
                .models(List.of(updateOrganizationModelPoliciesResponseModel()))
                .build();
    }

    public static GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability
            updateOrganizationModelPoliciesResponseDefaultAvailability() {
        return GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder.builder()
                .policyState(GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState.ENABLED)
                .editable(true)
                .build();
    }

    public static GitHubUpdateOrganizationModelPoliciesResponseModel updateOrganizationModelPoliciesResponseModel() {
        return GitHubUpdateOrganizationModelPoliciesResponseModelBuilder.builder()
                .modelName("model_name")
                .displayName("display_name")
                .policyState(GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState.ENABLED)
                .build();
    }

    public static GitHubUpdateRepositoryCodeReviewSettingsPayload updateRepositoryCodeReviewSettingsPayload() {
        return GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder.builder()
                .reviewEffort("review_effort")
                .severityFilter(GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter.NO_FILTER)
                .customInstructionsEnabled(true)
                .mcpEnabled(true)
                .crossRepoContextEnabled(true)
                .build();
    }
}
