package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CopilotCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForEnterpriseTeamsPayloadIsCopied() {
        final GitHubAddCopilotSeatsForEnterpriseTeamsPayload fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload();

        assertThat(GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForEnterpriseTeamsResponseIsCopied() {
        final GitHubAddCopilotSeatsForEnterpriseTeamsResponse fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsResponse();

        assertThat(GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForEnterpriseUsersPayloadIsCopied() {
        final GitHubAddCopilotSeatsForEnterpriseUsersPayload fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersPayload();

        assertThat(GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForEnterpriseUsersResponseIsCopied() {
        final GitHubAddCopilotSeatsForEnterpriseUsersResponse fixture =
                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseUsersResponse();

        assertThat(GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForTeamsPayloadIsCopied() {
        final GitHubAddCopilotSeatsForTeamsPayload fixture = CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload();

        assertThat(GitHubAddCopilotSeatsForTeamsPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForTeamsResponseIsCopied() {
        final GitHubAddCopilotSeatsForTeamsResponse fixture = CopilotCatalogFixtures.addCopilotSeatsForTeamsResponse();

        assertThat(GitHubAddCopilotSeatsForTeamsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForUsersPayloadIsCopied() {
        final GitHubAddCopilotSeatsForUsersPayload fixture = CopilotCatalogFixtures.addCopilotSeatsForUsersPayload();

        assertThat(GitHubAddCopilotSeatsForUsersPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddCopilotSeatsForUsersResponseIsCopied() {
        final GitHubAddCopilotSeatsForUsersResponse fixture = CopilotCatalogFixtures.addCopilotSeatsForUsersResponse();

        assertThat(GitHubAddCopilotSeatsForUsersResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOrganizationsToEnterpriseCodingAgentPolicyPayloadIsCopied() {
        final GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload fixture =
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload();

        assertThat(GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyIsCopied() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty fixture =
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomProperty();

        assertThat(GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadIsCopied() {
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload fixture =
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload();

        assertThat(GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForEnterpriseTeamsResponseIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseTeamsResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForEnterpriseUsersPayloadIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForEnterpriseUsersResponseIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForEnterpriseUsersResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForTeamsPayloadIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForTeamsPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForTeamsResponseIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForTeamsResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForUsersPayloadIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForUsersPayload fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload();

        assertThat(GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCancelCopilotSeatAssignmentForUsersResponseIsCopied() {
        final GitHubCancelCopilotSeatAssignmentForUsersResponse fixture =
                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersResponse();

        assertThat(GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodingAgentCustomPropertyIsCopied() {
        final GitHubCodingAgentCustomProperty fixture = CopilotCatalogFixtures.codingAgentCustomProperty();

        assertThat(GitHubCodingAgentCustomPropertyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotCloudAgentEnabledToolsIsCopied() {
        final GitHubCopilotCloudAgentEnabledTools fixture = CopilotCatalogFixtures.copilotCloudAgentEnabledTools();

        assertThat(GitHubCopilotCloudAgentEnabledToolsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotContentExclusionRuleIfAnyMatchIsCopied() {
        final GitHubCopilotContentExclusionRuleIfAnyMatch fixture =
                CopilotCatalogFixtures.copilotContentExclusionRuleIfAnyMatch();

        assertThat(GitHubCopilotContentExclusionRuleIfAnyMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotContentExclusionRuleIfNoneMatchIsCopied() {
        final GitHubCopilotContentExclusionRuleIfNoneMatch fixture =
                CopilotCatalogFixtures.copilotContentExclusionRuleIfNoneMatch();

        assertThat(GitHubCopilotContentExclusionRuleIfNoneMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotCustomAgentIsCopied() {
        final GitHubCopilotCustomAgent fixture = CopilotCatalogFixtures.copilotCustomAgent();

        assertThat(GitHubCopilotCustomAgentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotEnterpriseContentExclusionRuleIfAnyMatchIsCopied() {
        final GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch fixture =
                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfAnyMatch();

        assertThat(GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotEnterpriseContentExclusionRuleIfNoneMatchIsCopied() {
        final GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch fixture =
                CopilotCatalogFixtures.copilotEnterpriseContentExclusionRuleIfNoneMatch();

        assertThat(GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotEnterpriseOneDayUsageMetricsFilterIsCopied() {
        final GitHubCopilotEnterpriseOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotEnterpriseOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotEnterpriseReposOneDayReportFilterIsCopied() {
        final GitHubCopilotEnterpriseReposOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotEnterpriseReposOneDayReportFilter();

        assertThat(GitHubCopilotEnterpriseReposOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotEnterpriseUserTeamsOneDayReportFilterIsCopied() {
        final GitHubCopilotEnterpriseUserTeamsOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotEnterpriseUserTeamsOneDayReportFilter();

        assertThat(GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotOrganizationDetailsIsCopied() {
        final GitHubCopilotOrganizationDetails fixture = CopilotCatalogFixtures.copilotOrganizationDetails();

        assertThat(GitHubCopilotOrganizationDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotOrganizationOneDayUsageMetricsFilterIsCopied() {
        final GitHubCopilotOrganizationOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotOrganizationReposOneDayReportFilterIsCopied() {
        final GitHubCopilotOrganizationReposOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationReposOneDayReportFilter();

        assertThat(GitHubCopilotOrganizationReposOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotOrganizationSeatBreakdownIsCopied() {
        final GitHubCopilotOrganizationSeatBreakdown fixture =
                CopilotCatalogFixtures.copilotOrganizationSeatBreakdown();

        assertThat(GitHubCopilotOrganizationSeatBreakdownBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotOrganizationUserTeamsOneDayReportFilterIsCopied() {
        final GitHubCopilotOrganizationUserTeamsOneDayReportFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationUserTeamsOneDayReportFilter();

        assertThat(GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotOrganizationUsersOneDayUsageMetricsFilterIsCopied() {
        final GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotOrganizationUsersOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotSeatDetailsIsCopied() {
        final GitHubCopilotSeatDetails fixture = CopilotCatalogFixtures.copilotSeatDetails();

        assertThat(GitHubCopilotSeatDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotUsageMetrics1DayReportIsCopied() {
        final GitHubCopilotUsageMetrics1DayReport fixture = CopilotCatalogFixtures.copilotUsageMetrics1DayReport();

        assertThat(GitHubCopilotUsageMetrics1DayReportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotUsageMetrics28DayReportIsCopied() {
        final GitHubCopilotUsageMetrics28DayReport fixture = CopilotCatalogFixtures.copilotUsageMetrics28DayReport();

        assertThat(GitHubCopilotUsageMetrics28DayReportBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCopilotUsersOneDayUsageMetricsFilterIsCopied() {
        final GitHubCopilotUsersOneDayUsageMetricsFilter fixture =
                CopilotCatalogFixtures.copilotUsersOneDayUsageMetricsFilter();

        assertThat(GitHubCopilotUsersOneDayUsageMetricsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseCopilotCodeReviewPolicyIsCopied() {
        final GitHubEnterpriseCopilotCodeReviewPolicy fixture =
                CopilotCatalogFixtures.enterpriseCopilotCodeReviewPolicy();

        assertThat(GitHubEnterpriseCopilotCodeReviewPolicyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotCloudAgentConfigurationResponseIsCopied() {
        final GitHubGetCopilotCloudAgentConfigurationResponse fixture =
                CopilotCatalogFixtures.getCopilotCloudAgentConfigurationResponse();

        assertThat(GitHubGetCopilotCloudAgentConfigurationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotCodingAgentPermissionsOrganizationResponseIsCopied() {
        final GitHubGetCopilotCodingAgentPermissionsOrganizationResponse fixture =
                CopilotCatalogFixtures.getCopilotCodingAgentPermissionsOrganizationResponse();

        assertThat(GitHubGetCopilotCodingAgentPermissionsOrganizationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotCustomAgentsForEnterpriseResponseIsCopied() {
        final GitHubGetCopilotCustomAgentsForEnterpriseResponse fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsForEnterpriseResponse();

        assertThat(GitHubGetCopilotCustomAgentsForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotCustomAgentsSourceForEnterpriseResponseIsCopied() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponse();

        assertThat(GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationIsCopied() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganization fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseOrganization();

        assertThat(GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryIsCopied() {
        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository fixture =
                CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponseRepository();

        assertThat(GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotSeatDetailsForEnterpriseUserResponseIsCopied() {
        final GitHubGetCopilotSeatDetailsForEnterpriseUserResponse fixture =
                CopilotCatalogFixtures.getCopilotSeatDetailsForEnterpriseUserResponse();

        assertThat(GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotTeamCustomizationsPluginAssignmentIsCopied() {
        final GitHubGetCopilotTeamCustomizationsPluginAssignment fixture =
                CopilotCatalogFixtures.getCopilotTeamCustomizationsPluginAssignment();

        assertThat(GitHubGetCopilotTeamCustomizationsPluginAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCopilotTeamCustomizationsResponseIsCopied() {
        final GitHubGetCopilotTeamCustomizationsResponse fixture =
                CopilotCatalogFixtures.getCopilotTeamCustomizationsResponse();

        assertThat(GitHubGetCopilotTeamCustomizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrganizationFeaturePoliciesResponseIsCopied() {
        final GitHubGetOrganizationFeaturePoliciesResponse fixture =
                CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponse();

        assertThat(GitHubGetOrganizationFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrganizationFeaturePoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrganizationModelPoliciesResponseIsCopied() {
        final GitHubGetOrganizationModelPoliciesResponse fixture =
                CopilotCatalogFixtures.getOrganizationModelPoliciesResponse();

        assertThat(GitHubGetOrganizationModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrganizationModelPoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubGetOrganizationModelPoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.getOrganizationModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrganizationModelPoliciesResponseModelIsCopied() {
        final GitHubGetOrganizationModelPoliciesResponseModel fixture =
                CopilotCatalogFixtures.getOrganizationModelPoliciesResponseModel();

        assertThat(GitHubGetOrganizationModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetUsageRecordsFilterIsCopied() {
        final GitHubGetUsageRecordsFilter fixture = CopilotCatalogFixtures.getUsageRecordsFilter();

        assertThat(GitHubGetUsageRecordsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetUsageRecordsItemIsCopied() {
        final GitHubGetUsageRecordsItem fixture = CopilotCatalogFixtures.getUsageRecordsItem();

        assertThat(GitHubGetUsageRecordsItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseIsCopied() {
        final GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse fixture =
                CopilotCatalogFixtures.listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse();

        assertThat(GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCopilotSeatsForEnterpriseResponseIsCopied() {
        final GitHubListCopilotSeatsForEnterpriseResponse fixture =
                CopilotCatalogFixtures.listCopilotSeatsForEnterpriseResponse();

        assertThat(GitHubListCopilotSeatsForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCopilotSeatsResponseIsCopied() {
        final GitHubListCopilotSeatsResponse fixture = CopilotCatalogFixtures.listCopilotSeatsResponse();

        assertThat(GitHubListCopilotSeatsResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCopilotCodeReviewPolicyIsCopied() {
        final GitHubOrganizationCopilotCodeReviewPolicy fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewPolicy();

        assertThat(GitHubOrganizationCopilotCodeReviewPolicyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCopilotCodeReviewRunnerIsCopied() {
        final GitHubOrganizationCopilotCodeReviewRunner fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewRunner();

        assertThat(GitHubOrganizationCopilotCodeReviewRunnerBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCopilotCodeReviewSettingsIsCopied() {
        final GitHubOrganizationCopilotCodeReviewSettings fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewSettings();

        assertThat(GitHubOrganizationCopilotCodeReviewSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrganizationCopilotCodeReviewSettingsDefaultReviewEffortIsCopied() {
        final GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort fixture =
                CopilotCatalogFixtures.organizationCopilotCodeReviewSettingsDefaultReviewEffort();

        assertThat(GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadIsCopied() {
        final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload fixture =
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload();

        assertThat(GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyIsCopied() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty fixture =
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomProperty();

        assertThat(GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyCustomPropertyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadIsCopied() {
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload fixture =
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload();

        assertThat(GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCopilotCodeReviewSettingsIsCopied() {
        final GitHubRepositoryCopilotCodeReviewSettings fixture =
                CopilotCatalogFixtures.repositoryCopilotCodeReviewSettings();

        assertThat(GitHubRepositoryCopilotCodeReviewSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryCopilotCodeReviewSettingsReviewEffortIsCopied() {
        final GitHubRepositoryCopilotCodeReviewSettingsReviewEffort fixture =
                CopilotCatalogFixtures.repositoryCopilotCodeReviewSettingsReviewEffort();

        assertThat(GitHubRepositoryCopilotCodeReviewSettingsReviewEffortBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCodingAgentPermissionsOrganizationPayloadIsCopied() {
        final GitHubSetCopilotCodingAgentPermissionsOrganizationPayload fixture =
                CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload();

        assertThat(GitHubSetCopilotCodingAgentPermissionsOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadIsCopied() {
        final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload fixture =
                CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload();

        assertThat(GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotContentExclusionForEnterpriseResponseIsCopied() {
        final GitHubSetCopilotContentExclusionForEnterpriseResponse fixture =
                CopilotCatalogFixtures.setCopilotContentExclusionForEnterpriseResponse();

        assertThat(GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotContentExclusionForOrganizationResponseIsCopied() {
        final GitHubSetCopilotContentExclusionForOrganizationResponse fixture =
                CopilotCatalogFixtures.setCopilotContentExclusionForOrganizationResponse();

        assertThat(GitHubSetCopilotContentExclusionForOrganizationResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCustomAgentsSourceForEnterprisePayloadIsCopied() {
        final GitHubSetCopilotCustomAgentsSourceForEnterprisePayload fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterprisePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCustomAgentsSourceForEnterpriseResponseIsCopied() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponse();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationIsCopied() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganization fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponseOrganization();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseOrganizationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryIsCopied() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponseRepository();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetIsCopied() {
        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset fixture =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponseRuleset();

        assertThat(GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotTeamCustomizationsPayloadIsCopied() {
        final GitHubSetCopilotTeamCustomizationsPayload fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload();

        assertThat(GitHubSetCopilotTeamCustomizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotTeamCustomizationsPluginAssignmentIsCopied() {
        final GitHubSetCopilotTeamCustomizationsPluginAssignment fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsPluginAssignment();

        assertThat(GitHubSetCopilotTeamCustomizationsPluginAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotTeamCustomizationsResponseIsCopied() {
        final GitHubSetCopilotTeamCustomizationsResponse fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsResponse();

        assertThat(GitHubSetCopilotTeamCustomizationsResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetCopilotTeamCustomizationsResponsePluginAssignmentIsCopied() {
        final GitHubSetCopilotTeamCustomizationsResponsePluginAssignment fixture =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsResponsePluginAssignment();

        assertThat(GitHubSetCopilotTeamCustomizationsResponsePluginAssignmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetEnterpriseCodeReviewPolicyPayloadIsCopied() {
        final GitHubSetEnterpriseCodeReviewPolicyPayload fixture =
                CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload();

        assertThat(GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetEnterpriseCodingAgentPolicyPayloadIsCopied() {
        final GitHubSetEnterpriseCodingAgentPolicyPayload fixture =
                CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload();

        assertThat(GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetEnterpriseCopilotInTheCloudPolicyPayloadIsCopied() {
        final GitHubSetEnterpriseCopilotInTheCloudPolicyPayload fixture =
                CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload();

        assertThat(GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetOrganizationCodeReviewPolicyPayloadIsCopied() {
        final GitHubSetOrganizationCodeReviewPolicyPayload fixture =
                CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload();

        assertThat(GitHubSetOrganizationCodeReviewPolicyPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetOrganizationCodeReviewRunnerPayloadIsCopied() {
        final GitHubSetOrganizationCodeReviewRunnerPayload fixture =
                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload();

        assertThat(GitHubSetOrganizationCodeReviewRunnerPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationCodeReviewSettingsPayloadIsCopied() {
        final GitHubUpdateOrganizationCodeReviewSettingsPayload fixture =
                CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload();

        assertThat(GitHubUpdateOrganizationCodeReviewSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationFeaturePoliciesDefaultAvailabilityIsCopied() {
        final GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesDefaultAvailability();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationFeaturePoliciesPayloadIsCopied() {
        final GitHubUpdateOrganizationFeaturePoliciesPayload fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationFeaturePoliciesResponseIsCopied() {
        final GitHubUpdateOrganizationFeaturePoliciesResponse fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesResponse();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationModelPoliciesDefaultAvailabilityIsCopied() {
        final GitHubUpdateOrganizationModelPoliciesDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesDefaultAvailability();

        assertThat(GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationModelPoliciesModelIsCopied() {
        final GitHubUpdateOrganizationModelPoliciesModel fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesModel();

        assertThat(GitHubUpdateOrganizationModelPoliciesModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationModelPoliciesPayloadIsCopied() {
        final GitHubUpdateOrganizationModelPoliciesPayload fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload();

        assertThat(GitHubUpdateOrganizationModelPoliciesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationModelPoliciesResponseIsCopied() {
        final GitHubUpdateOrganizationModelPoliciesResponse fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesResponse();

        assertThat(GitHubUpdateOrganizationModelPoliciesResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationModelPoliciesResponseDefaultAvailabilityIsCopied() {
        final GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesResponseDefaultAvailability();

        assertThat(GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateOrganizationModelPoliciesResponseModelIsCopied() {
        final GitHubUpdateOrganizationModelPoliciesResponseModel fixture =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesResponseModel();

        assertThat(GitHubUpdateOrganizationModelPoliciesResponseModelBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRepositoryCodeReviewSettingsPayloadIsCopied() {
        final GitHubUpdateRepositoryCodeReviewSettingsPayload fixture =
                CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload();

        assertThat(GitHubUpdateRepositoryCodeReviewSettingsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
