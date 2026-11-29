package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BillingCatalogFixturesTest {

    @Test
    void addResourceToCostCenterPayload_shouldEqualItsBuilderCopy() {
        final GitHubAddResourceToCostCenterPayload fixture = BillingCatalogFixtures.addResourceToCostCenterPayload();

        assertThat(GitHubAddResourceToCostCenterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addResourceToCostCenterResponse_shouldEqualItsBuilderCopy() {
        final GitHubAddResourceToCostCenterResponse fixture = BillingCatalogFixtures.addResourceToCostCenterResponse();

        assertThat(GitHubAddResourceToCostCenterResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void addResourceToCostCenterResponseReassignedResource_shouldEqualItsBuilderCopy() {
        final GitHubAddResourceToCostCenterResponseReassignedResource fixture =
                BillingCatalogFixtures.addResourceToCostCenterResponseReassignedResource();

        assertThat(GitHubAddResourceToCostCenterResponseReassignedResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportGhe_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportGhe fixture = BillingCatalogFixtures.billingAiCreditUsageReportGhe();

        assertThat(GitHubBillingAiCreditUsageReportGheBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportGheCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportGheCostCenter fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportGheCostCenter();

        assertThat(GitHubBillingAiCreditUsageReportGheCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportGheTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportGheTimePeriod fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportGheTimePeriod();

        assertThat(GitHubBillingAiCreditUsageReportGheTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportGheUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportGheUsageItem fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem();

        assertThat(GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportOrg_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportOrg fixture = BillingCatalogFixtures.billingAiCreditUsageReportOrg();

        assertThat(GitHubBillingAiCreditUsageReportOrgBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportOrgTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportOrgTimePeriod fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportOrgTimePeriod();

        assertThat(GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportOrgUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportOrgUsageItem fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem();

        assertThat(GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportUser_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportUser fixture = BillingCatalogFixtures.billingAiCreditUsageReportUser();

        assertThat(GitHubBillingAiCreditUsageReportUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportUserTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportUserTimePeriod fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportUserTimePeriod();

        assertThat(GitHubBillingAiCreditUsageReportUserTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingAiCreditUsageReportUserUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingAiCreditUsageReportUserUsageItem fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem();

        assertThat(GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingCostCenterMembership_shouldEqualItsBuilderCopy() {
        final GitHubBillingCostCenterMembership fixture = BillingCatalogFixtures.billingCostCenterMembership();

        assertThat(GitHubBillingCostCenterMembershipBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingCostCenterMembershipMembership_shouldEqualItsBuilderCopy() {
        final GitHubBillingCostCenterMembershipMembership fixture =
                BillingCatalogFixtures.billingCostCenterMembershipMembership();

        assertThat(GitHubBillingCostCenterMembershipMembershipBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingCostCenterMembershipMembershipCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubBillingCostCenterMembershipMembershipCostCenter fixture =
                BillingCatalogFixtures.billingCostCenterMembershipMembershipCostCenter();

        assertThat(GitHubBillingCostCenterMembershipMembershipCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingCostCenterMembershipResource_shouldEqualItsBuilderCopy() {
        final GitHubBillingCostCenterMembershipResource fixture =
                BillingCatalogFixtures.billingCostCenterMembershipResource();

        assertThat(GitHubBillingCostCenterMembershipResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingCostCenterMembershipResourceIdentifier_shouldEqualItsBuilderCopy() {
        final GitHubBillingCostCenterMembershipResourceIdentifier fixture =
                BillingCatalogFixtures.billingCostCenterMembershipResourceIdentifier();

        assertThat(GitHubBillingCostCenterMembershipResourceIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportGhe_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportGhe fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGhe();

        assertThat(GitHubBillingPremiumRequestUsageReportGheBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportGheCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportGheCostCenter fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGheCostCenter();

        assertThat(GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportGheTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportGheTimePeriod fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGheTimePeriod();

        assertThat(GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportGheUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportGheUsageItem fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGheUsageItem();

        assertThat(GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportOrg_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportOrg fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportOrg();

        assertThat(GitHubBillingPremiumRequestUsageReportOrgBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportOrgTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportOrgTimePeriod fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportOrgTimePeriod();

        assertThat(GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportOrgUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportOrgUsageItem fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportOrgUsageItem();

        assertThat(GitHubBillingPremiumRequestUsageReportOrgUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportUser_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportUser fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportUser();

        assertThat(GitHubBillingPremiumRequestUsageReportUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportUserTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportUserTimePeriod fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportUserTimePeriod();

        assertThat(GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingPremiumRequestUsageReportUserUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingPremiumRequestUsageReportUserUsageItem fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportUserUsageItem();

        assertThat(GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageReport_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageReport fixture = BillingCatalogFixtures.billingUsageReport();

        assertThat(GitHubBillingUsageReportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void billingUsageReportUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageReportUsageItem fixture = BillingCatalogFixtures.billingUsageReportUsageItem();

        assertThat(GitHubBillingUsageReportUsageItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageReportUser_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageReportUser fixture = BillingCatalogFixtures.billingUsageReportUser();

        assertThat(GitHubBillingUsageReportUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void billingUsageReportUserUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageReportUserUsageItem fixture = BillingCatalogFixtures.billingUsageReportUserUsageItem();

        assertThat(GitHubBillingUsageReportUserUsageItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportGhe_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportGhe fixture = BillingCatalogFixtures.billingUsageSummaryReportGhe();

        assertThat(GitHubBillingUsageSummaryReportGheBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportGheCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportGheCostCenter fixture =
                BillingCatalogFixtures.billingUsageSummaryReportGheCostCenter();

        assertThat(GitHubBillingUsageSummaryReportGheCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportGheTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportGheTimePeriod fixture =
                BillingCatalogFixtures.billingUsageSummaryReportGheTimePeriod();

        assertThat(GitHubBillingUsageSummaryReportGheTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportGheUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportGheUsageItem fixture =
                BillingCatalogFixtures.billingUsageSummaryReportGheUsageItem();

        assertThat(GitHubBillingUsageSummaryReportGheUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportOrg_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportOrg fixture = BillingCatalogFixtures.billingUsageSummaryReportOrg();

        assertThat(GitHubBillingUsageSummaryReportOrgBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportOrgTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportOrgTimePeriod fixture =
                BillingCatalogFixtures.billingUsageSummaryReportOrgTimePeriod();

        assertThat(GitHubBillingUsageSummaryReportOrgTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportOrgUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportOrgUsageItem fixture =
                BillingCatalogFixtures.billingUsageSummaryReportOrgUsageItem();

        assertThat(GitHubBillingUsageSummaryReportOrgUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportUser_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportUser fixture = BillingCatalogFixtures.billingUsageSummaryReportUser();

        assertThat(GitHubBillingUsageSummaryReportUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportUserTimePeriod_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportUserTimePeriod fixture =
                BillingCatalogFixtures.billingUsageSummaryReportUserTimePeriod();

        assertThat(GitHubBillingUsageSummaryReportUserTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void billingUsageSummaryReportUserUsageItem_shouldEqualItsBuilderCopy() {
        final GitHubBillingUsageSummaryReportUserUsageItem fixture =
                BillingCatalogFixtures.billingUsageSummaryReportUserUsageItem();

        assertThat(GitHubBillingUsageSummaryReportUserUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void budget_shouldEqualItsBuilderCopy() {
        final GitHubBudget fixture = BillingCatalogFixtures.budget();

        assertThat(GitHubBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void budgetBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubBudgetBudgetAlerting fixture = BillingCatalogFixtures.budgetBudgetAlerting();

        assertThat(GitHubBudgetBudgetAlertingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createBudget_shouldEqualItsBuilderCopy() {
        final GitHubCreateBudget fixture = BillingCatalogFixtures.createBudget();

        assertThat(GitHubCreateBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createBudgetBudget_shouldEqualItsBuilderCopy() {
        final GitHubCreateBudgetBudget fixture = BillingCatalogFixtures.createBudgetBudget();

        assertThat(GitHubCreateBudgetBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createBudgetBudgetBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubCreateBudgetBudgetBudgetAlerting fixture =
                BillingCatalogFixtures.createBudgetBudgetBudgetAlerting();

        assertThat(GitHubCreateBudgetBudgetBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createBudgetPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateBudgetPayload fixture = BillingCatalogFixtures.createBudgetPayload();

        assertThat(GitHubCreateBudgetPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createBudgetPayloadBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubCreateBudgetPayloadBudgetAlerting fixture =
                BillingCatalogFixtures.createBudgetPayloadBudgetAlerting();

        assertThat(GitHubCreateBudgetPayloadBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createCostCenterPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCostCenterPayload fixture = BillingCatalogFixtures.createCostCenterPayload();

        assertThat(GitHubCreateCostCenterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCostCenterResponse_shouldEqualItsBuilderCopy() {
        final GitHubCreateCostCenterResponse fixture = BillingCatalogFixtures.createCostCenterResponse();

        assertThat(GitHubCreateCostCenterResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCostCenterResponseAiCreditPoolState_shouldEqualItsBuilderCopy() {
        final GitHubCreateCostCenterResponseAiCreditPoolState fixture =
                BillingCatalogFixtures.createCostCenterResponseAiCreditPoolState();

        assertThat(GitHubCreateCostCenterResponseAiCreditPoolStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createCostCenterResponseResource_shouldEqualItsBuilderCopy() {
        final GitHubCreateCostCenterResponseResource fixture =
                BillingCatalogFixtures.createCostCenterResponseResource();

        assertThat(GitHubCreateCostCenterResponseResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrganizationBudgetBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrganizationBudgetBudgetAlerting fixture =
                BillingCatalogFixtures.createOrganizationBudgetBudgetAlerting();

        assertThat(GitHubCreateOrganizationBudgetBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createOrganizationBudgetPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateOrganizationBudgetPayload fixture = BillingCatalogFixtures.createOrganizationBudgetPayload();

        assertThat(GitHubCreateOrganizationBudgetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createUsageReportExportPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateUsageReportExportPayload fixture = BillingCatalogFixtures.createUsageReportExportPayload();

        assertThat(GitHubCreateUsageReportExportPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteBudget_shouldEqualItsBuilderCopy() {
        final GitHubDeleteBudget fixture = BillingCatalogFixtures.deleteBudget();

        assertThat(GitHubDeleteBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubDeleteCostCenter fixture = BillingCatalogFixtures.deleteCostCenter();

        assertThat(GitHubDeleteCostCenterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAllBudgets_shouldEqualItsBuilderCopy() {
        final GitHubGetAllBudgets fixture = BillingCatalogFixtures.getAllBudgets();

        assertThat(GitHubGetAllBudgetsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAllBudgetsEffectiveBudget_shouldEqualItsBuilderCopy() {
        final GitHubGetAllBudgetsEffectiveBudget fixture = BillingCatalogFixtures.getAllBudgetsEffectiveBudget();

        assertThat(GitHubGetAllBudgetsEffectiveBudgetBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getAllBudgetsFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetAllBudgetsFilter fixture = BillingCatalogFixtures.getAllBudgetsFilter();

        assertThat(GitHubGetAllBudgetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAllBudgetsOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetAllBudgetsOrgFilter fixture = BillingCatalogFixtures.getAllBudgetsOrgFilter();

        assertThat(GitHubGetAllBudgetsOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAllCostCenters_shouldEqualItsBuilderCopy() {
        final GitHubGetAllCostCenters fixture = BillingCatalogFixtures.getAllCostCenters();

        assertThat(GitHubGetAllCostCentersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getAllCostCentersCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubGetAllCostCentersCostCenter fixture = BillingCatalogFixtures.getAllCostCentersCostCenter();

        assertThat(GitHubGetAllCostCentersCostCenterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getAllCostCentersCostCenterAiCreditPoolState_shouldEqualItsBuilderCopy() {
        final GitHubGetAllCostCentersCostCenterAiCreditPoolState fixture =
                BillingCatalogFixtures.getAllCostCentersCostCenterAiCreditPoolState();

        assertThat(GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getAllCostCentersCostCenterResource_shouldEqualItsBuilderCopy() {
        final GitHubGetAllCostCentersCostCenterResource fixture =
                BillingCatalogFixtures.getAllCostCentersCostCenterResource();

        assertThat(GitHubGetAllCostCentersCostCenterResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getAllCostCentersFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetAllCostCentersFilter fixture = BillingCatalogFixtures.getAllCostCentersFilter();

        assertThat(GitHubGetAllCostCentersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getBudget_shouldEqualItsBuilderCopy() {
        final GitHubGetBudget fixture = BillingCatalogFixtures.getBudget();

        assertThat(GitHubGetBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getBudgetBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubGetBudgetBudgetAlerting fixture = BillingCatalogFixtures.getBudgetBudgetAlerting();

        assertThat(GitHubGetBudgetBudgetAlertingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getBudgetUserStates_shouldEqualItsBuilderCopy() {
        final GitHubGetBudgetUserStates fixture = BillingCatalogFixtures.getBudgetUserStates();

        assertThat(GitHubGetBudgetUserStatesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getBudgetUserStatesFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetBudgetUserStatesFilter fixture = BillingCatalogFixtures.getBudgetUserStatesFilter();

        assertThat(GitHubGetBudgetUserStatesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getBudgetUserStatesUserState_shouldEqualItsBuilderCopy() {
        final GitHubGetBudgetUserStatesUserState fixture = BillingCatalogFixtures.getBudgetUserStatesUserState();

        assertThat(GitHubGetBudgetUserStatesUserStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubGetCostCenter fixture = BillingCatalogFixtures.getCostCenter();

        assertThat(GitHubGetCostCenterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getCostCenterAiCreditPoolState_shouldEqualItsBuilderCopy() {
        final GitHubGetCostCenterAiCreditPoolState fixture = BillingCatalogFixtures.getCostCenterAiCreditPoolState();

        assertThat(GitHubGetCostCenterAiCreditPoolStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getCostCenterMembershipFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetCostCenterMembershipFilter fixture = BillingCatalogFixtures.getCostCenterMembershipFilter();

        assertThat(GitHubGetCostCenterMembershipFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getCostCenterResource_shouldEqualItsBuilderCopy() {
        final GitHubGetCostCenterResource fixture = BillingCatalogFixtures.getCostCenterResource();

        assertThat(GitHubGetCostCenterResourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getGithubAdvancedSecurityBillingOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubAdvancedSecurityBillingOrgFilter fixture =
                BillingCatalogFixtures.getGithubAdvancedSecurityBillingOrgFilter();

        assertThat(GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingAiCreditUsageReportGheFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingAiCreditUsageReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingAiCreditUsageReportGheFilter();

        assertThat(GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingAiCreditUsageReportOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingAiCreditUsageReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingAiCreditUsageReportOrgFilter();

        assertThat(GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingAiCreditUsageReportUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingAiCreditUsageReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingAiCreditUsageReportUserFilter();

        assertThat(GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportGheFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingPremiumRequestUsageReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportGheFilter();

        assertThat(GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportOrgFilter();

        assertThat(GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingPremiumRequestUsageReportUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingPremiumRequestUsageReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportUserFilter();

        assertThat(GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingUsageReportGheFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingUsageReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageReportGheFilter();

        assertThat(GitHubGetGithubBillingUsageReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingUsageReportOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingUsageReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageReportOrgFilter();

        assertThat(GitHubGetGithubBillingUsageReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingUsageReportUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingUsageReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageReportUserFilter();

        assertThat(GitHubGetGithubBillingUsageReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingUsageSummaryReportGheFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingUsageSummaryReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageSummaryReportGheFilter();

        assertThat(GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingUsageSummaryReportOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingUsageSummaryReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageSummaryReportOrgFilter();

        assertThat(GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void getGithubBillingUsageSummaryReportUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetGithubBillingUsageSummaryReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageSummaryReportUserFilter();

        assertThat(GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeResourceFromCostCenterPayload_shouldEqualItsBuilderCopy() {
        final GitHubRemoveResourceFromCostCenterPayload fixture =
                BillingCatalogFixtures.removeResourceFromCostCenterPayload();

        assertThat(GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void removeResourceFromCostCenterResponse_shouldEqualItsBuilderCopy() {
        final GitHubRemoveResourceFromCostCenterResponse fixture =
                BillingCatalogFixtures.removeResourceFromCostCenterResponse();

        assertThat(GitHubRemoveResourceFromCostCenterResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBudget_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBudget fixture = BillingCatalogFixtures.updateBudget();

        assertThat(GitHubUpdateBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateBudgetBudget_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBudgetBudget fixture = BillingCatalogFixtures.updateBudgetBudget();

        assertThat(GitHubUpdateBudgetBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateBudgetBudgetBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBudgetBudgetBudgetAlerting fixture =
                BillingCatalogFixtures.updateBudgetBudgetBudgetAlerting();

        assertThat(GitHubUpdateBudgetBudgetBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateBudgetOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBudgetOrgPayload fixture = BillingCatalogFixtures.updateBudgetOrgPayload();

        assertThat(GitHubUpdateBudgetOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateBudgetPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBudgetPayload fixture = BillingCatalogFixtures.updateBudgetPayload();

        assertThat(GitHubUpdateBudgetPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateBudgetPayloadBudgetAlerting_shouldEqualItsBuilderCopy() {
        final GitHubUpdateBudgetPayloadBudgetAlerting fixture =
                BillingCatalogFixtures.updateBudgetPayloadBudgetAlerting();

        assertThat(GitHubUpdateBudgetPayloadBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCostCenter_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCostCenter fixture = BillingCatalogFixtures.updateCostCenter();

        assertThat(GitHubUpdateCostCenterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCostCenterAiCreditPoolState_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCostCenterAiCreditPoolState fixture =
                BillingCatalogFixtures.updateCostCenterAiCreditPoolState();

        assertThat(GitHubUpdateCostCenterAiCreditPoolStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCostCenterPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCostCenterPayload fixture = BillingCatalogFixtures.updateCostCenterPayload();

        assertThat(GitHubUpdateCostCenterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateCostCenterResource_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCostCenterResource fixture = BillingCatalogFixtures.updateCostCenterResource();

        assertThat(GitHubUpdateCostCenterResourceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void usageReportExport_shouldEqualItsBuilderCopy() {
        final GitHubUsageReportExport fixture = BillingCatalogFixtures.usageReportExport();

        assertThat(GitHubUsageReportExportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void usageReportExportList_shouldEqualItsBuilderCopy() {
        final GitHubUsageReportExportList fixture = BillingCatalogFixtures.usageReportExportList();

        assertThat(GitHubUsageReportExportListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
