package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CopilotCatalogFixturesTest {

    @Test
    void addCopilotSeatsForEnterpriseTeamsPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForEnterpriseTeamsPayload fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload();

        assertThat(GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForEnterpriseTeamsResponse_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForEnterpriseTeamsResponse fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsResponse();

        assertThat(GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForEnterpriseUsersPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForEnterpriseUsersPayload fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload();

        assertThat(GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForEnterpriseUsersResponse_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForEnterpriseUsersResponse fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersResponse();

        assertThat(GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForTeamsPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForTeamsPayload fixture = CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload();

        assertThat(GitHubAddCopilotSeatsForTeamsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForTeamsResponse_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForTeamsResponse fixture = CopilotCatalogFixtures.addCopilotSeatsForTeamsResponse();

        assertThat(GitHubAddCopilotSeatsForTeamsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForUsersPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForUsersPayload fixture = CopilotCatalogFixtures.addCopilotSeatsForUsersPayload();

        assertThat(GitHubAddCopilotSeatsForUsersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addCopilotSeatsForUsersResponse_shouldEqualItsBuilderCopy() {
        final GitHubAddCopilotSeatsForUsersResponse fixture = CopilotCatalogFixtures.addCopilotSeatsForUsersResponse();

        assertThat(GitHubAddCopilotSeatsForUsersResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload fixture =
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload();

        assertThat(GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForEnterpriseTeamsPayload_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForEnterpriseTeamsResponse_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForEnterpriseUsersPayload_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForEnterpriseUsersResponse_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForTeamsPayload_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForTeamsPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForTeamsResponse_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForTeamsResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForUsersPayload_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForUsersPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void cancelCopilotSeatAssignmentForUsersResponse_shouldEqualItsBuilderCopy() {
        final GitHubCancelCopilotSeatAssignmentForUsersResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void codingAgentCustomProperty_shouldEqualItsBuilderCopy() {
        final GitHubCodingAgentCustomProperty fixture = CopilotCatalogFixtures.codingAgentCustomProperty();

        assertThat(GitHubCodingAgentCustomPropertyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotCloudAgentEnabledTools_shouldEqualItsBuilderCopy() {
        final GitHubCopilotCloudAgentEnabledTools fixture = CopilotCatalogFixtures.copilotCloudAgentEnabledTools();

        assertThat(GitHubCopilotCloudAgentEnabledToolsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotContentExclusionRuleIfAnyMatch_shouldEqualItsBuilderCopy() {
        final GitHubCopilotContentExclusionRuleIfAnyMatch fixture =
                CopilotCatalogFixtures.copilotContentExclusionRuleIfAnyMatch();

        assertThat(GitHubCopilotContentExclusionRuleIfAnyMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotContentExclusionRuleIfNoneMatch_shouldEqualItsBuilderCopy() {
        final GitHubCopilotContentExclusionRuleIfNoneMatch fixture =
                CopilotCatalogFixtures.copilotContentExclusionRuleIfNoneMatch();

        assertThat(GitHubCopilotContentExclusionRuleIfNoneMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotCustomAgent_shouldEqualItsBuilderCopy() {
        final GitHubCopilotCustomAgent fixture = CopilotCatalogFixtures.copilotCustomAgent();

        assertThat(GitHubCopilotCustomAgentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void copilotEnterpriseContentExclusionRuleIfAnyMatch_shouldEqualItsBuilderCopy() {
        final GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch fixture =
                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfAnyMatch();

        assertThat(GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotEnterpriseContentExclusionRuleIfNoneMatch_shouldEqualItsBuilderCopy() {
        final GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch fixture =
                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfNoneMatch();

        assertThat(GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotEnterpriseOneDayUsageMetricsFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotEnterpriseOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotEnterpriseOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotEnterpriseReposOneDayReportFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotEnterpriseReposOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotEnterpriseReposOneDayReportFilter();

        assertThat(GitHubCopilotEnterpriseReposOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotEnterpriseUserTeamsOneDayReportFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotEnterpriseUserTeamsOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotEnterpriseUserTeamsOneDayReportFilter();

        assertThat(GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotOrganizationDetails_shouldEqualItsBuilderCopy() {
        final GitHubCopilotOrganizationDetails fixture = CopilotCatalogFixtures.copilotOrganizationDetails();

        assertThat(GitHubCopilotOrganizationDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotOrganizationOneDayUsageMetricsFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotOrganizationOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotOrganizationReposOneDayReportFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotOrganizationReposOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationReposOneDayReportFilter();

        assertThat(GitHubCopilotOrganizationReposOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotOrganizationSeatBreakdown_shouldEqualItsBuilderCopy() {
        final GitHubCopilotOrganizationSeatBreakdown fixture =
                CopilotCatalogFixtures.copilotOrganizationSeatBreakdown();

        assertThat(GitHubCopilotOrganizationSeatBreakdownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotOrganizationUserTeamsOneDayReportFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotOrganizationUserTeamsOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationUserTeamsOneDayReportFilter();

        assertThat(GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotOrganizationUsersOneDayUsageMetricsFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationUsersOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotSeatDetails_shouldEqualItsBuilderCopy() {
        final GitHubCopilotSeatDetails fixture = CopilotCatalogFixtures.copilotSeatDetails();

        assertThat(GitHubCopilotSeatDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void copilotUsageMetrics1DayReport_shouldEqualItsBuilderCopy() {
        final GitHubCopilotUsageMetrics1DayReport fixture = CopilotCatalogFixtures.copilotUsageMetrics1DayReport();

        assertThat(GitHubCopilotUsageMetrics1DayReportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotUsageMetrics28DayReport_shouldEqualItsBuilderCopy() {
        final GitHubCopilotUsageMetrics28DayReport fixture = CopilotCatalogFixtures.copilotUsageMetrics28DayReport();

        assertThat(GitHubCopilotUsageMetrics28DayReportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void copilotUsersOneDayUsageMetricsFilter_shouldEqualItsBuilderCopy() {
        final GitHubCopilotUsersOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotUsersOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotUsersOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseCopilotCodeReviewPolicy_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseCopilotCodeReviewPolicy fixture =
                CopilotCatalogFixtures.enterpriseCopilotCodeReviewPolicy();

        assertThat(GitHubEnterpriseCopilotCodeReviewPolicyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotCloudAgentConfigurationResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotCloudAgentConfigurationResponse fixture =
                CopilotCatalogFixtures.getCopilotCloudAgentConfigurationResponse();

        assertThat(GitHubGetCopilotCloudAgentConfigurationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganizationResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotCodingAgentPermissionsOrganizationResponse fixture =
                CopilotCatalogFixtures.getCopilotCodingAgentPermissionsOrganizationResponse();

        assertThat(GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotCustomAgentsForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotCustomAgentsForEnterpriseResponse fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsForEnterpriseResponse();

        assertThat(GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponse();

        assertThat(GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterpriseResponseOrganization_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseOrganization();

        assertThat(GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterpriseResponseRepository_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseRepository();

        assertThat(GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotSeatDetailsForEnterpriseUserResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotSeatDetailsForEnterpriseUserResponse fixture =
                CopilotCatalogFixtures.getCopilotSeatDetailsForEnterpriseUserResponse();

        assertThat(GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotTeamCustomizationsPluginAssignment_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotTeamCustomizationsPluginAssignment fixture =
                CopilotCatalogFixtures.getCopilotTeamCustomizationsPluginAssignment();

        assertThat(GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getCopilotTeamCustomizationsResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetCopilotTeamCustomizationsResponse fixture =
                CopilotCatalogFixtures.getCopilotTeamCustomizationsResponse();

        assertThat(GitHubGetCopilotTeamCustomizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrganizationFeaturePoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetOrganizationFeaturePoliciesResponse fixture =
                CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponse();

        assertThat(GitHubGetOrganizationFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrganizationFeaturePoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrganizationModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetOrganizationModelPoliciesResponse fixture =
                CopilotCatalogFixtures.getOrganizationModelPoliciesResponse();

        assertThat(GitHubGetOrganizationModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrganizationModelPoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubGetOrganizationModelPoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.getOrganizationModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getOrganizationModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubGetOrganizationModelPoliciesResponseModel fixture =
                CopilotCatalogFixtures.getOrganizationModelPoliciesResponseModel();

        assertThat(GitHubGetOrganizationModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getUsageRecordsFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetUsageRecordsFilter fixture = CopilotCatalogFixtures.getUsageRecordsFilter();

        assertThat(GitHubGetUsageRecordsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getUsageRecordsItem_shouldEqualItsBuilderCopy() {
        final GitHubGetUsageRecordsItem fixture = CopilotCatalogFixtures.getUsageRecordsItem();

        assertThat(GitHubGetUsageRecordsItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse_shouldEqualItsBuilderCopy() {
        final GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse fixture =
                CopilotCatalogFixtures.listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse();

        assertThat(GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listCopilotSeatsForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubListCopilotSeatsForEnterpriseResponse fixture =
                CopilotCatalogFixtures.listCopilotSeatsForEnterpriseResponse();

        assertThat(GitHubListCopilotSeatsForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listCopilotSeatsResponse_shouldEqualItsBuilderCopy() {
        final GitHubListCopilotSeatsResponse fixture = CopilotCatalogFixtures.listCopilotSeatsResponse();

        assertThat(GitHubListCopilotSeatsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationCopilotCodeReviewPolicy_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCopilotCodeReviewPolicy fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewPolicy();

        assertThat(GitHubOrganizationCopilotCodeReviewPolicyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationCopilotCodeReviewRunner_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCopilotCodeReviewRunner fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewRunner();

        assertThat(GitHubOrganizationCopilotCodeReviewRunnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationCopilotCodeReviewSettings_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCopilotCodeReviewSettings fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewSettings();

        assertThat(GitHubOrganizationCopilotCodeReviewSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void organizationCopilotCodeReviewSettingsDefaultReviewEffort_shouldEqualItsBuilderCopy() {
        final GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewSettingsDefaultReviewEffort();

        assertThat(GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload fixture =
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload();

        assertThat(GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryCopilotCodeReviewSettings_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryCopilotCodeReviewSettings fixture =
                CopilotCatalogFixtures.repositoryCopilotCodeReviewSettings();

        assertThat(GitHubRepositoryCopilotCodeReviewSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void repositoryCopilotCodeReviewSettingsReviewEffort_shouldEqualItsBuilderCopy() {
        final GitHubRepositoryCopilotCodeReviewSettingsReviewEffort fixture =
                CopilotCatalogFixtures.repositoryCopilotCodeReviewSettingsReviewEffort();

        assertThat(GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCodingAgentPermissionsOrganizationPayload fixture =
                CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload();

        assertThat(GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload fixture =
                CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload();

        assertThat(GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotContentExclusionForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotContentExclusionForEnterpriseResponse fixture =
                CopilotCatalogFixtures.setCopilotContentExclusionForEnterpriseResponse();

        assertThat(GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotContentExclusionForOrganizationResponse_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotContentExclusionForOrganizationResponse fixture =
                CopilotCatalogFixtures.setCopilotContentExclusionForOrganizationResponse();

        assertThat(GitHubSetCopilotContentExclusionForOrganizationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprisePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCustomAgentsSourceForEnterprisePayload fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterpriseResponse_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponse();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterpriseResponseOrganization_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponseOrganization();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterpriseResponseRepository_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponseRepository();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterpriseResponseRuleset_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponseRuleset();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotTeamCustomizationsPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotTeamCustomizationsPayload fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload();

        assertThat(GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotTeamCustomizationsPluginAssignment_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotTeamCustomizationsPluginAssignment fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsPluginAssignment();

        assertThat(GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotTeamCustomizationsResponse_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotTeamCustomizationsResponse fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsResponse();

        assertThat(GitHubSetCopilotTeamCustomizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setCopilotTeamCustomizationsResponsePluginAssignment_shouldEqualItsBuilderCopy() {
        final GitHubSetCopilotTeamCustomizationsResponsePluginAssignment fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsResponsePluginAssignment();

        assertThat(GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setEnterpriseCodeReviewPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetEnterpriseCodeReviewPolicyPayload fixture =
                CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload();

        assertThat(GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setEnterpriseCodingAgentPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetEnterpriseCodingAgentPolicyPayload fixture =
                CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload();

        assertThat(GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setOrganizationCodeReviewPolicyPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetOrganizationCodeReviewPolicyPayload fixture =
                CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload();

        assertThat(GitHubSetOrganizationCodeReviewPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setOrganizationCodeReviewRunnerPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetOrganizationCodeReviewRunnerPayload fixture =
                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload();

        assertThat(GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationCodeReviewSettingsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationCodeReviewSettingsPayload fixture =
                CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload();

        assertThat(GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationFeaturePoliciesDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesDefaultAvailability();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationFeaturePoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationFeaturePoliciesPayload fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationFeaturePoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationFeaturePoliciesResponse fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesResponse();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationFeaturePoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationModelPoliciesDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationModelPoliciesDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesDefaultAvailability();

        assertThat(GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationModelPoliciesModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationModelPoliciesModel fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesModel();

        assertThat(GitHubUpdateOrganizationModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationModelPoliciesPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationModelPoliciesPayload fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload();

        assertThat(GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationModelPoliciesResponse_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationModelPoliciesResponse fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesResponse();

        assertThat(GitHubUpdateOrganizationModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationModelPoliciesResponseDefaultAvailability_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateOrganizationModelPoliciesResponseModel_shouldEqualItsBuilderCopy() {
        final GitHubUpdateOrganizationModelPoliciesResponseModel fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesResponseModel();

        assertThat(GitHubUpdateOrganizationModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateRepositoryCodeReviewSettingsPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRepositoryCodeReviewSettingsPayload fixture =
                CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload();

        assertThat(GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
