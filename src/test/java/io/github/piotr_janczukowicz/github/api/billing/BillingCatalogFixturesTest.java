package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BillingCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAddResourceToCostCenterPayloadIsCopied() {
        final GitHubAddResourceToCostCenterPayload fixture = BillingCatalogFixtures.addResourceToCostCenterPayload();

        assertThat(GitHubAddResourceToCostCenterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddResourceToCostCenterResponseIsCopied() {
        final GitHubAddResourceToCostCenterResponse fixture = BillingCatalogFixtures.addResourceToCostCenterResponse();

        assertThat(GitHubAddResourceToCostCenterResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAddResourceToCostCenterResponseReassignedResourceIsCopied() {
        final GitHubAddResourceToCostCenterResponseReassignedResource fixture =
                BillingCatalogFixtures.addResourceToCostCenterResponseReassignedResource();

        assertThat(GitHubAddResourceToCostCenterResponseReassignedResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportGheIsCopied() {
        final GitHubBillingAiCreditUsageReportGhe fixture = BillingCatalogFixtures.billingAiCreditUsageReportGhe();

        assertThat(GitHubBillingAiCreditUsageReportGheBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportGheCostCenterIsCopied() {
        final GitHubBillingAiCreditUsageReportGheCostCenter fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportGheCostCenter();

        assertThat(GitHubBillingAiCreditUsageReportGheCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportGheTimePeriodIsCopied() {
        final GitHubBillingAiCreditUsageReportGheTimePeriod fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportGheTimePeriod();

        assertThat(GitHubBillingAiCreditUsageReportGheTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportGheUsageItemIsCopied() {
        final GitHubBillingAiCreditUsageReportGheUsageItem fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportGheUsageItem();

        assertThat(GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportOrgIsCopied() {
        final GitHubBillingAiCreditUsageReportOrg fixture = BillingCatalogFixtures.billingAiCreditUsageReportOrg();

        assertThat(GitHubBillingAiCreditUsageReportOrgBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportOrgTimePeriodIsCopied() {
        final GitHubBillingAiCreditUsageReportOrgTimePeriod fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportOrgTimePeriod();

        assertThat(GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportOrgUsageItemIsCopied() {
        final GitHubBillingAiCreditUsageReportOrgUsageItem fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportOrgUsageItem();

        assertThat(GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportUserIsCopied() {
        final GitHubBillingAiCreditUsageReportUser fixture = BillingCatalogFixtures.billingAiCreditUsageReportUser();

        assertThat(GitHubBillingAiCreditUsageReportUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportUserTimePeriodIsCopied() {
        final GitHubBillingAiCreditUsageReportUserTimePeriod fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportUserTimePeriod();

        assertThat(GitHubBillingAiCreditUsageReportUserTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingAiCreditUsageReportUserUsageItemIsCopied() {
        final GitHubBillingAiCreditUsageReportUserUsageItem fixture =
                BillingCatalogFixtures.billingAiCreditUsageReportUserUsageItem();

        assertThat(GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingCostCenterMembershipIsCopied() {
        final GitHubBillingCostCenterMembership fixture = BillingCatalogFixtures.billingCostCenterMembership();

        assertThat(GitHubBillingCostCenterMembershipBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingCostCenterMembershipMembershipIsCopied() {
        final GitHubBillingCostCenterMembershipMembership fixture =
                BillingCatalogFixtures.billingCostCenterMembershipMembership();

        assertThat(GitHubBillingCostCenterMembershipMembershipBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingCostCenterMembershipMembershipCostCenterIsCopied() {
        final GitHubBillingCostCenterMembershipMembershipCostCenter fixture =
                BillingCatalogFixtures.billingCostCenterMembershipMembershipCostCenter();

        assertThat(GitHubBillingCostCenterMembershipMembershipCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingCostCenterMembershipResourceIsCopied() {
        final GitHubBillingCostCenterMembershipResource fixture =
                BillingCatalogFixtures.billingCostCenterMembershipResource();

        assertThat(GitHubBillingCostCenterMembershipResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingCostCenterMembershipResourceIdentifierIsCopied() {
        final GitHubBillingCostCenterMembershipResourceIdentifier fixture =
                BillingCatalogFixtures.billingCostCenterMembershipResourceIdentifier();

        assertThat(GitHubBillingCostCenterMembershipResourceIdentifierBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportGheIsCopied() {
        final GitHubBillingPremiumRequestUsageReportGhe fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGhe();

        assertThat(GitHubBillingPremiumRequestUsageReportGheBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportGheCostCenterIsCopied() {
        final GitHubBillingPremiumRequestUsageReportGheCostCenter fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGheCostCenter();

        assertThat(GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportGheTimePeriodIsCopied() {
        final GitHubBillingPremiumRequestUsageReportGheTimePeriod fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGheTimePeriod();

        assertThat(GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportGheUsageItemIsCopied() {
        final GitHubBillingPremiumRequestUsageReportGheUsageItem fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportGheUsageItem();

        assertThat(GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportOrgIsCopied() {
        final GitHubBillingPremiumRequestUsageReportOrg fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportOrg();

        assertThat(GitHubBillingPremiumRequestUsageReportOrgBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportOrgTimePeriodIsCopied() {
        final GitHubBillingPremiumRequestUsageReportOrgTimePeriod fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportOrgTimePeriod();

        assertThat(GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportOrgUsageItemIsCopied() {
        final GitHubBillingPremiumRequestUsageReportOrgUsageItem fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportOrgUsageItem();

        assertThat(GitHubBillingPremiumRequestUsageReportOrgUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportUserIsCopied() {
        final GitHubBillingPremiumRequestUsageReportUser fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportUser();

        assertThat(GitHubBillingPremiumRequestUsageReportUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportUserTimePeriodIsCopied() {
        final GitHubBillingPremiumRequestUsageReportUserTimePeriod fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportUserTimePeriod();

        assertThat(GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingPremiumRequestUsageReportUserUsageItemIsCopied() {
        final GitHubBillingPremiumRequestUsageReportUserUsageItem fixture =
                BillingCatalogFixtures.billingPremiumRequestUsageReportUserUsageItem();

        assertThat(GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageReportIsCopied() {
        final GitHubBillingUsageReport fixture = BillingCatalogFixtures.billingUsageReport();

        assertThat(GitHubBillingUsageReportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageReportUsageItemIsCopied() {
        final GitHubBillingUsageReportUsageItem fixture = BillingCatalogFixtures.billingUsageReportUsageItem();

        assertThat(GitHubBillingUsageReportUsageItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageReportUserIsCopied() {
        final GitHubBillingUsageReportUser fixture = BillingCatalogFixtures.billingUsageReportUser();

        assertThat(GitHubBillingUsageReportUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageReportUserUsageItemIsCopied() {
        final GitHubBillingUsageReportUserUsageItem fixture = BillingCatalogFixtures.billingUsageReportUserUsageItem();

        assertThat(GitHubBillingUsageReportUserUsageItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportGheIsCopied() {
        final GitHubBillingUsageSummaryReportGhe fixture = BillingCatalogFixtures.billingUsageSummaryReportGhe();

        assertThat(GitHubBillingUsageSummaryReportGheBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportGheCostCenterIsCopied() {
        final GitHubBillingUsageSummaryReportGheCostCenter fixture =
                BillingCatalogFixtures.billingUsageSummaryReportGheCostCenter();

        assertThat(GitHubBillingUsageSummaryReportGheCostCenterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportGheTimePeriodIsCopied() {
        final GitHubBillingUsageSummaryReportGheTimePeriod fixture =
                BillingCatalogFixtures.billingUsageSummaryReportGheTimePeriod();

        assertThat(GitHubBillingUsageSummaryReportGheTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportGheUsageItemIsCopied() {
        final GitHubBillingUsageSummaryReportGheUsageItem fixture =
                BillingCatalogFixtures.billingUsageSummaryReportGheUsageItem();

        assertThat(GitHubBillingUsageSummaryReportGheUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportOrgIsCopied() {
        final GitHubBillingUsageSummaryReportOrg fixture = BillingCatalogFixtures.billingUsageSummaryReportOrg();

        assertThat(GitHubBillingUsageSummaryReportOrgBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportOrgTimePeriodIsCopied() {
        final GitHubBillingUsageSummaryReportOrgTimePeriod fixture =
                BillingCatalogFixtures.billingUsageSummaryReportOrgTimePeriod();

        assertThat(GitHubBillingUsageSummaryReportOrgTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportOrgUsageItemIsCopied() {
        final GitHubBillingUsageSummaryReportOrgUsageItem fixture =
                BillingCatalogFixtures.billingUsageSummaryReportOrgUsageItem();

        assertThat(GitHubBillingUsageSummaryReportOrgUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportUserIsCopied() {
        final GitHubBillingUsageSummaryReportUser fixture = BillingCatalogFixtures.billingUsageSummaryReportUser();

        assertThat(GitHubBillingUsageSummaryReportUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportUserTimePeriodIsCopied() {
        final GitHubBillingUsageSummaryReportUserTimePeriod fixture =
                BillingCatalogFixtures.billingUsageSummaryReportUserTimePeriod();

        assertThat(GitHubBillingUsageSummaryReportUserTimePeriodBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillingUsageSummaryReportUserUsageItemIsCopied() {
        final GitHubBillingUsageSummaryReportUserUsageItem fixture =
                BillingCatalogFixtures.billingUsageSummaryReportUserUsageItem();

        assertThat(GitHubBillingUsageSummaryReportUserUsageItemBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBudgetIsCopied() {
        final GitHubBudget fixture = BillingCatalogFixtures.budget();

        assertThat(GitHubBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBudgetBudgetAlertingIsCopied() {
        final GitHubBudgetBudgetAlerting fixture = BillingCatalogFixtures.budgetBudgetAlerting();

        assertThat(GitHubBudgetBudgetAlertingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBudgetThresholdsValueIsCopied() {
        final GitHubBudgetThresholdsValue fixture = BillingCatalogFixtures.budgetThresholdsValue();

        assertThat(GitHubBudgetThresholdsValueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBudgetIsCopied() {
        final GitHubCreateBudget fixture = BillingCatalogFixtures.createBudget();

        assertThat(GitHubCreateBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBudgetBudgetIsCopied() {
        final GitHubCreateBudgetBudget fixture = BillingCatalogFixtures.createBudgetBudget();

        assertThat(GitHubCreateBudgetBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBudgetBudgetBudgetAlertingIsCopied() {
        final GitHubCreateBudgetBudgetBudgetAlerting fixture =
                BillingCatalogFixtures.createBudgetBudgetBudgetAlerting();

        assertThat(GitHubCreateBudgetBudgetBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBudgetPayloadIsCopied() {
        final GitHubCreateBudgetPayload fixture = BillingCatalogFixtures.createBudgetPayload();

        assertThat(GitHubCreateBudgetPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBudgetPayloadBudgetAlertingIsCopied() {
        final GitHubCreateBudgetPayloadBudgetAlerting fixture =
                BillingCatalogFixtures.createBudgetPayloadBudgetAlerting();

        assertThat(GitHubCreateBudgetPayloadBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCostCenterPayloadIsCopied() {
        final GitHubCreateCostCenterPayload fixture = BillingCatalogFixtures.createCostCenterPayload();

        assertThat(GitHubCreateCostCenterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCostCenterResponseIsCopied() {
        final GitHubCreateCostCenterResponse fixture = BillingCatalogFixtures.createCostCenterResponse();

        assertThat(GitHubCreateCostCenterResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCostCenterResponseAiCreditPoolStateIsCopied() {
        final GitHubCreateCostCenterResponseAiCreditPoolState fixture =
                BillingCatalogFixtures.createCostCenterResponseAiCreditPoolState();

        assertThat(GitHubCreateCostCenterResponseAiCreditPoolStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCostCenterResponseResourceIsCopied() {
        final GitHubCreateCostCenterResponseResource fixture =
                BillingCatalogFixtures.createCostCenterResponseResource();

        assertThat(GitHubCreateCostCenterResponseResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrganizationBudgetBudgetAlertingIsCopied() {
        final GitHubCreateOrganizationBudgetBudgetAlerting fixture =
                BillingCatalogFixtures.createOrganizationBudgetBudgetAlerting();

        assertThat(GitHubCreateOrganizationBudgetBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateOrganizationBudgetPayloadIsCopied() {
        final GitHubCreateOrganizationBudgetPayload fixture = BillingCatalogFixtures.createOrganizationBudgetPayload();

        assertThat(GitHubCreateOrganizationBudgetPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateUsageReportExportPayloadIsCopied() {
        final GitHubCreateUsageReportExportPayload fixture = BillingCatalogFixtures.createUsageReportExportPayload();

        assertThat(GitHubCreateUsageReportExportPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteBudgetIsCopied() {
        final GitHubDeleteBudget fixture = BillingCatalogFixtures.deleteBudget();

        assertThat(GitHubDeleteBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteCostCenterIsCopied() {
        final GitHubDeleteCostCenter fixture = BillingCatalogFixtures.deleteCostCenter();

        assertThat(GitHubDeleteCostCenterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllBudgetsIsCopied() {
        final GitHubGetAllBudgets fixture = BillingCatalogFixtures.getAllBudgets();

        assertThat(GitHubGetAllBudgetsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllBudgetsEffectiveBudgetIsCopied() {
        final GitHubGetAllBudgetsEffectiveBudget fixture = BillingCatalogFixtures.getAllBudgetsEffectiveBudget();

        assertThat(GitHubGetAllBudgetsEffectiveBudgetBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllBudgetsFilterIsCopied() {
        final GitHubGetAllBudgetsFilter fixture = BillingCatalogFixtures.getAllBudgetsFilter();

        assertThat(GitHubGetAllBudgetsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllBudgetsOrgFilterIsCopied() {
        final GitHubGetAllBudgetsOrgFilter fixture = BillingCatalogFixtures.getAllBudgetsOrgFilter();

        assertThat(GitHubGetAllBudgetsOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllCostCentersIsCopied() {
        final GitHubGetAllCostCenters fixture = BillingCatalogFixtures.getAllCostCenters();

        assertThat(GitHubGetAllCostCentersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllCostCentersCostCenterIsCopied() {
        final GitHubGetAllCostCentersCostCenter fixture = BillingCatalogFixtures.getAllCostCentersCostCenter();

        assertThat(GitHubGetAllCostCentersCostCenterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllCostCentersCostCenterAiCreditPoolStateIsCopied() {
        final GitHubGetAllCostCentersCostCenterAiCreditPoolState fixture =
                BillingCatalogFixtures.getAllCostCentersCostCenterAiCreditPoolState();

        assertThat(GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllCostCentersCostCenterResourceIsCopied() {
        final GitHubGetAllCostCentersCostCenterResource fixture =
                BillingCatalogFixtures.getAllCostCentersCostCenterResource();

        assertThat(GitHubGetAllCostCentersCostCenterResourceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAllCostCentersFilterIsCopied() {
        final GitHubGetAllCostCentersFilter fixture = BillingCatalogFixtures.getAllCostCentersFilter();

        assertThat(GitHubGetAllCostCentersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetBudgetIsCopied() {
        final GitHubGetBudget fixture = BillingCatalogFixtures.getBudget();

        assertThat(GitHubGetBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetBudgetBudgetAlertingIsCopied() {
        final GitHubGetBudgetBudgetAlerting fixture = BillingCatalogFixtures.getBudgetBudgetAlerting();

        assertThat(GitHubGetBudgetBudgetAlertingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetBudgetUserStatesIsCopied() {
        final GitHubGetBudgetUserStates fixture = BillingCatalogFixtures.getBudgetUserStates();

        assertThat(GitHubGetBudgetUserStatesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetBudgetUserStatesFilterIsCopied() {
        final GitHubGetBudgetUserStatesFilter fixture = BillingCatalogFixtures.getBudgetUserStatesFilter();

        assertThat(GitHubGetBudgetUserStatesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetBudgetUserStatesUserStateIsCopied() {
        final GitHubGetBudgetUserStatesUserState fixture = BillingCatalogFixtures.getBudgetUserStatesUserState();

        assertThat(GitHubGetBudgetUserStatesUserStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCostCenterIsCopied() {
        final GitHubGetCostCenter fixture = BillingCatalogFixtures.getCostCenter();

        assertThat(GitHubGetCostCenterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCostCenterAiCreditPoolStateIsCopied() {
        final GitHubGetCostCenterAiCreditPoolState fixture = BillingCatalogFixtures.getCostCenterAiCreditPoolState();

        assertThat(GitHubGetCostCenterAiCreditPoolStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCostCenterMembershipFilterIsCopied() {
        final GitHubGetCostCenterMembershipFilter fixture = BillingCatalogFixtures.getCostCenterMembershipFilter();

        assertThat(GitHubGetCostCenterMembershipFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetCostCenterResourceIsCopied() {
        final GitHubGetCostCenterResource fixture = BillingCatalogFixtures.getCostCenterResource();

        assertThat(GitHubGetCostCenterResourceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubAdvancedSecurityBillingOrgFilterIsCopied() {
        final GitHubGetGithubAdvancedSecurityBillingOrgFilter fixture =
                BillingCatalogFixtures.getGithubAdvancedSecurityBillingOrgFilter();

        assertThat(GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingAiCreditUsageReportGheFilterIsCopied() {
        final GitHubGetGithubBillingAiCreditUsageReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingAiCreditUsageReportGheFilter();

        assertThat(GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingAiCreditUsageReportOrgFilterIsCopied() {
        final GitHubGetGithubBillingAiCreditUsageReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingAiCreditUsageReportOrgFilter();

        assertThat(GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingAiCreditUsageReportUserFilterIsCopied() {
        final GitHubGetGithubBillingAiCreditUsageReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingAiCreditUsageReportUserFilter();

        assertThat(GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingPremiumRequestUsageReportGheFilterIsCopied() {
        final GitHubGetGithubBillingPremiumRequestUsageReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportGheFilter();

        assertThat(GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingPremiumRequestUsageReportOrgFilterIsCopied() {
        final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportOrgFilter();

        assertThat(GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingPremiumRequestUsageReportUserFilterIsCopied() {
        final GitHubGetGithubBillingPremiumRequestUsageReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingPremiumRequestUsageReportUserFilter();

        assertThat(GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingUsageReportGheFilterIsCopied() {
        final GitHubGetGithubBillingUsageReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageReportGheFilter();

        assertThat(GitHubGetGithubBillingUsageReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingUsageReportOrgFilterIsCopied() {
        final GitHubGetGithubBillingUsageReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageReportOrgFilter();

        assertThat(GitHubGetGithubBillingUsageReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingUsageReportUserFilterIsCopied() {
        final GitHubGetGithubBillingUsageReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageReportUserFilter();

        assertThat(GitHubGetGithubBillingUsageReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingUsageSummaryReportGheFilterIsCopied() {
        final GitHubGetGithubBillingUsageSummaryReportGheFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageSummaryReportGheFilter();

        assertThat(GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingUsageSummaryReportOrgFilterIsCopied() {
        final GitHubGetGithubBillingUsageSummaryReportOrgFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageSummaryReportOrgFilter();

        assertThat(GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetGithubBillingUsageSummaryReportUserFilterIsCopied() {
        final GitHubGetGithubBillingUsageSummaryReportUserFilter fixture =
                BillingCatalogFixtures.getGithubBillingUsageSummaryReportUserFilter();

        assertThat(GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveResourceFromCostCenterPayloadIsCopied() {
        final GitHubRemoveResourceFromCostCenterPayload fixture =
                BillingCatalogFixtures.removeResourceFromCostCenterPayload();

        assertThat(GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoveResourceFromCostCenterResponseIsCopied() {
        final GitHubRemoveResourceFromCostCenterResponse fixture =
                BillingCatalogFixtures.removeResourceFromCostCenterResponse();

        assertThat(GitHubRemoveResourceFromCostCenterResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBudgetIsCopied() {
        final GitHubUpdateBudget fixture = BillingCatalogFixtures.updateBudget();

        assertThat(GitHubUpdateBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBudgetBudgetIsCopied() {
        final GitHubUpdateBudgetBudget fixture = BillingCatalogFixtures.updateBudgetBudget();

        assertThat(GitHubUpdateBudgetBudgetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBudgetBudgetBudgetAlertingIsCopied() {
        final GitHubUpdateBudgetBudgetBudgetAlerting fixture =
                BillingCatalogFixtures.updateBudgetBudgetBudgetAlerting();

        assertThat(GitHubUpdateBudgetBudgetBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBudgetOrgPayloadIsCopied() {
        final GitHubUpdateBudgetOrgPayload fixture = BillingCatalogFixtures.updateBudgetOrgPayload();

        assertThat(GitHubUpdateBudgetOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBudgetPayloadIsCopied() {
        final GitHubUpdateBudgetPayload fixture = BillingCatalogFixtures.updateBudgetPayload();

        assertThat(GitHubUpdateBudgetPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBudgetPayloadBudgetAlertingIsCopied() {
        final GitHubUpdateBudgetPayloadBudgetAlerting fixture =
                BillingCatalogFixtures.updateBudgetPayloadBudgetAlerting();

        assertThat(GitHubUpdateBudgetPayloadBudgetAlertingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCostCenterIsCopied() {
        final GitHubUpdateCostCenter fixture = BillingCatalogFixtures.updateCostCenter();

        assertThat(GitHubUpdateCostCenterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCostCenterAiCreditPoolStateIsCopied() {
        final GitHubUpdateCostCenterAiCreditPoolState fixture =
                BillingCatalogFixtures.updateCostCenterAiCreditPoolState();

        assertThat(GitHubUpdateCostCenterAiCreditPoolStateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCostCenterPayloadIsCopied() {
        final GitHubUpdateCostCenterPayload fixture = BillingCatalogFixtures.updateCostCenterPayload();

        assertThat(GitHubUpdateCostCenterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCostCenterResourceIsCopied() {
        final GitHubUpdateCostCenterResource fixture = BillingCatalogFixtures.updateCostCenterResource();

        assertThat(GitHubUpdateCostCenterResourceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsageReportExportIsCopied() {
        final GitHubUsageReportExport fixture = BillingCatalogFixtures.usageReportExport();

        assertThat(GitHubUsageReportExportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsageReportExportListIsCopied() {
        final GitHubUsageReportExportList fixture = BillingCatalogFixtures.usageReportExportList();

        assertThat(GitHubUsageReportExportListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
