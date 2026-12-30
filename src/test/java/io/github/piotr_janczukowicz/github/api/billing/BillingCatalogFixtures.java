package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class BillingCatalogFixtures {

    private BillingCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddResourceToCostCenterPayload addResourceToCostCenterPayload() {
        return GitHubAddResourceToCostCenterPayloadBuilder.builder()
                .users(List.of("user"))
                .build();
    }

    public static GitHubAddResourceToCostCenterResponse addResourceToCostCenterResponse() {
        return GitHubAddResourceToCostCenterResponseBuilder.builder()
                .message("message")
                .reassignedResources(List.of(addResourceToCostCenterResponseReassignedResource()))
                .build();
    }

    public static GitHubAddResourceToCostCenterResponseReassignedResource
            addResourceToCostCenterResponseReassignedResource() {
        return GitHubAddResourceToCostCenterResponseReassignedResourceBuilder.builder()
                .resourceType("resource_type")
                .name("name")
                .previousCostCenter("previous_cost_center")
                .build();
    }

    public static GitHubBillingAiCreditUsageReportGhe billingAiCreditUsageReportGhe() {
        return GitHubBillingAiCreditUsageReportGheBuilder.builder()
                .timePeriod(billingAiCreditUsageReportGheTimePeriod())
                .enterprise("enterprise")
                .user("user")
                .organization("organization")
                .product("product")
                .model("model")
                .costCenter(billingAiCreditUsageReportGheCostCenter())
                .usageItems(List.of(billingAiCreditUsageReportGheUsageItem()))
                .build();
    }

    public static GitHubBillingAiCreditUsageReportGheCostCenter billingAiCreditUsageReportGheCostCenter() {
        return GitHubBillingAiCreditUsageReportGheCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .build();
    }

    public static GitHubBillingAiCreditUsageReportGheTimePeriod billingAiCreditUsageReportGheTimePeriod() {
        return GitHubBillingAiCreditUsageReportGheTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingAiCreditUsageReportGheUsageItem billingAiCreditUsageReportGheUsageItem() {
        return GitHubBillingAiCreditUsageReportGheUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .model("model")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .tokenInput(3_000_000_000L)
                .tokenOutput(3_000_000_000L)
                .tokenImageInput(3_000_000_000L)
                .tokenImageOutput(3_000_000_000L)
                .tokenCacheRead(3_000_000_000L)
                .tokenCacheWrite(3_000_000_000L)
                .build();
    }

    public static GitHubBillingAiCreditUsageReportOrg billingAiCreditUsageReportOrg() {
        return GitHubBillingAiCreditUsageReportOrgBuilder.builder()
                .timePeriod(billingAiCreditUsageReportOrgTimePeriod())
                .organization("organization")
                .user("user")
                .product("product")
                .model("model")
                .usageItems(List.of(billingAiCreditUsageReportOrgUsageItem()))
                .build();
    }

    public static GitHubBillingAiCreditUsageReportOrgTimePeriod billingAiCreditUsageReportOrgTimePeriod() {
        return GitHubBillingAiCreditUsageReportOrgTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingAiCreditUsageReportOrgUsageItem billingAiCreditUsageReportOrgUsageItem() {
        return GitHubBillingAiCreditUsageReportOrgUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .model("model")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .tokenInput(3_000_000_000L)
                .tokenOutput(3_000_000_000L)
                .tokenImageInput(3_000_000_000L)
                .tokenImageOutput(3_000_000_000L)
                .tokenCacheRead(3_000_000_000L)
                .tokenCacheWrite(3_000_000_000L)
                .build();
    }

    public static GitHubBillingAiCreditUsageReportUser billingAiCreditUsageReportUser() {
        return GitHubBillingAiCreditUsageReportUserBuilder.builder()
                .timePeriod(billingAiCreditUsageReportUserTimePeriod())
                .user("user")
                .product("product")
                .model("model")
                .usageItems(List.of(billingAiCreditUsageReportUserUsageItem()))
                .build();
    }

    public static GitHubBillingAiCreditUsageReportUserTimePeriod billingAiCreditUsageReportUserTimePeriod() {
        return GitHubBillingAiCreditUsageReportUserTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingAiCreditUsageReportUserUsageItem billingAiCreditUsageReportUserUsageItem() {
        return GitHubBillingAiCreditUsageReportUserUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .model("model")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .tokenInput(3_000_000_000L)
                .tokenOutput(3_000_000_000L)
                .tokenImageInput(3_000_000_000L)
                .tokenImageOutput(3_000_000_000L)
                .tokenCacheRead(3_000_000_000L)
                .tokenCacheWrite(3_000_000_000L)
                .build();
    }

    public static GitHubBillingCostCenterMembership billingCostCenterMembership() {
        return GitHubBillingCostCenterMembershipBuilder.builder()
                .resource(billingCostCenterMembershipResource())
                .memberships(List.of(billingCostCenterMembershipMembership()))
                .build();
    }

    public static GitHubBillingCostCenterMembershipMembership billingCostCenterMembershipMembership() {
        return GitHubBillingCostCenterMembershipMembershipBuilder.builder()
                .costCenter(billingCostCenterMembershipMembershipCostCenter())
                .build();
    }

    public static GitHubBillingCostCenterMembershipMembershipCostCenter
            billingCostCenterMembershipMembershipCostCenter() {
        return GitHubBillingCostCenterMembershipMembershipCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .build();
    }

    public static GitHubBillingCostCenterMembershipResource billingCostCenterMembershipResource() {
        return GitHubBillingCostCenterMembershipResourceBuilder.builder()
                .type(GitHubBillingCostCenterMembershipResourceType.USER)
                .identifier(billingCostCenterMembershipResourceIdentifier())
                .build();
    }

    public static GitHubBillingCostCenterMembershipResourceIdentifier billingCostCenterMembershipResourceIdentifier() {
        return GitHubBillingCostCenterMembershipResourceIdentifierBuilder.builder()
                .login("login")
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportGhe billingPremiumRequestUsageReportGhe() {
        return GitHubBillingPremiumRequestUsageReportGheBuilder.builder()
                .timePeriod(billingPremiumRequestUsageReportGheTimePeriod())
                .enterprise("enterprise")
                .user("user")
                .organization("organization")
                .product("product")
                .model("model")
                .costCenter(billingPremiumRequestUsageReportGheCostCenter())
                .usageItems(List.of(billingPremiumRequestUsageReportGheUsageItem()))
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportGheCostCenter billingPremiumRequestUsageReportGheCostCenter() {
        return GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportGheTimePeriod billingPremiumRequestUsageReportGheTimePeriod() {
        return GitHubBillingPremiumRequestUsageReportGheTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportGheUsageItem billingPremiumRequestUsageReportGheUsageItem() {
        return GitHubBillingPremiumRequestUsageReportGheUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .model("model")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportOrg billingPremiumRequestUsageReportOrg() {
        return GitHubBillingPremiumRequestUsageReportOrgBuilder.builder()
                .timePeriod(billingPremiumRequestUsageReportOrgTimePeriod())
                .organization("organization")
                .user("user")
                .product("product")
                .model("model")
                .usageItems(List.of(billingPremiumRequestUsageReportOrgUsageItem()))
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportOrgTimePeriod billingPremiumRequestUsageReportOrgTimePeriod() {
        return GitHubBillingPremiumRequestUsageReportOrgTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportOrgUsageItem billingPremiumRequestUsageReportOrgUsageItem() {
        return GitHubBillingPremiumRequestUsageReportOrgUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .model("model")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportUser billingPremiumRequestUsageReportUser() {
        return GitHubBillingPremiumRequestUsageReportUserBuilder.builder()
                .timePeriod(billingPremiumRequestUsageReportUserTimePeriod())
                .user("user")
                .product("product")
                .model("model")
                .usageItems(List.of(billingPremiumRequestUsageReportUserUsageItem()))
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportUserTimePeriod
            billingPremiumRequestUsageReportUserTimePeriod() {
        return GitHubBillingPremiumRequestUsageReportUserTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingPremiumRequestUsageReportUserUsageItem billingPremiumRequestUsageReportUserUsageItem() {
        return GitHubBillingPremiumRequestUsageReportUserUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .model("model")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .build();
    }

    public static GitHubBillingUsageReport billingUsageReport() {
        return GitHubBillingUsageReportBuilder.builder()
                .usageItems(List.of(billingUsageReportUsageItem()))
                .build();
    }

    public static GitHubBillingUsageReportUsageItem billingUsageReportUsageItem() {
        return GitHubBillingUsageReportUsageItemBuilder.builder()
                .date(LocalDate.parse("2026-01-01"))
                .product("product")
                .sku("sku")
                .quantity(1)
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossAmount(1.5)
                .discountAmount(1.5)
                .netAmount(1.5)
                .organizationName("organizationName")
                .repositoryName("repositoryName")
                .build();
    }

    public static GitHubBillingUsageReportUser billingUsageReportUser() {
        return GitHubBillingUsageReportUserBuilder.builder()
                .usageItems(List.of(billingUsageReportUserUsageItem()))
                .build();
    }

    public static GitHubBillingUsageReportUserUsageItem billingUsageReportUserUsageItem() {
        return GitHubBillingUsageReportUserUsageItemBuilder.builder()
                .date(LocalDate.parse("2026-01-01"))
                .product("product")
                .sku("sku")
                .quantity(1)
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossAmount(1.5)
                .discountAmount(1.5)
                .netAmount(1.5)
                .repositoryName("repositoryName")
                .build();
    }

    public static GitHubBillingUsageSummaryReportGhe billingUsageSummaryReportGhe() {
        return GitHubBillingUsageSummaryReportGheBuilder.builder()
                .timePeriod(billingUsageSummaryReportGheTimePeriod())
                .enterprise("enterprise")
                .organization("organization")
                .repository("repository")
                .product("product")
                .sku("sku")
                .costCenter(billingUsageSummaryReportGheCostCenter())
                .usageItems(List.of(billingUsageSummaryReportGheUsageItem()))
                .build();
    }

    public static GitHubBillingUsageSummaryReportGheCostCenter billingUsageSummaryReportGheCostCenter() {
        return GitHubBillingUsageSummaryReportGheCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .build();
    }

    public static GitHubBillingUsageSummaryReportGheTimePeriod billingUsageSummaryReportGheTimePeriod() {
        return GitHubBillingUsageSummaryReportGheTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingUsageSummaryReportGheUsageItem billingUsageSummaryReportGheUsageItem() {
        return GitHubBillingUsageSummaryReportGheUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .build();
    }

    public static GitHubBillingUsageSummaryReportOrg billingUsageSummaryReportOrg() {
        return GitHubBillingUsageSummaryReportOrgBuilder.builder()
                .timePeriod(billingUsageSummaryReportOrgTimePeriod())
                .organization("organization")
                .repository("repository")
                .product("product")
                .sku("sku")
                .usageItems(List.of(billingUsageSummaryReportOrgUsageItem()))
                .build();
    }

    public static GitHubBillingUsageSummaryReportOrgTimePeriod billingUsageSummaryReportOrgTimePeriod() {
        return GitHubBillingUsageSummaryReportOrgTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingUsageSummaryReportOrgUsageItem billingUsageSummaryReportOrgUsageItem() {
        return GitHubBillingUsageSummaryReportOrgUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .build();
    }

    public static GitHubBillingUsageSummaryReportUser billingUsageSummaryReportUser() {
        return GitHubBillingUsageSummaryReportUserBuilder.builder()
                .timePeriod(billingUsageSummaryReportUserTimePeriod())
                .user("user")
                .repository("repository")
                .product("product")
                .sku("sku")
                .usageItems(List.of(billingUsageSummaryReportUserUsageItem()))
                .build();
    }

    public static GitHubBillingUsageSummaryReportUserTimePeriod billingUsageSummaryReportUserTimePeriod() {
        return GitHubBillingUsageSummaryReportUserTimePeriodBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubBillingUsageSummaryReportUserUsageItem billingUsageSummaryReportUserUsageItem() {
        return GitHubBillingUsageSummaryReportUserUsageItemBuilder.builder()
                .product("product")
                .sku("sku")
                .unitType("unitType")
                .pricePerUnit(1.5)
                .grossQuantity(1.5)
                .grossAmount(1.5)
                .discountQuantity(1.5)
                .discountAmount(1.5)
                .netQuantity(1.5)
                .netAmount(1.5)
                .build();
    }

    public static GitHubBudget budget() {
        return GitHubBudgetBuilder.builder()
                .id("2066deda-923f-43f9-88d2-62395a28c0cdd")
                .budgetType(GitHubBudgetBudgetType.SKU_PRICING)
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetScope(GitHubBudgetBudgetScope.ENTERPRISE)
                .budgetEntityName("octocat/hello-world")
                .budgetEntityId("550e8400-e29b-41d4-a716-446655440000")
                .user("octocat")
                .consumedAmount(1.5)
                .budgetThresholds(Map.of("key", budgetThresholdsValue()))
                .budgetProductSku("budget_product_sku")
                .budgetAlerting(budgetBudgetAlerting())
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubBudgetBudgetAlerting budgetBudgetAlerting() {
        return GitHubBudgetBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubBudgetThresholdsValue budgetThresholdsValue() {
        return GitHubBudgetThresholdsValueBuilder.builder().userCount(1).build();
    }

    public static GitHubCreateBudget createBudget() {
        return GitHubCreateBudgetBuilder.builder()
                .message("message")
                .budget(createBudgetBudget())
                .build();
    }

    public static GitHubCreateBudgetBudget createBudgetBudget() {
        return GitHubCreateBudgetBudgetBuilder.builder()
                .id("id")
                .budgetScope(GitHubBudgetBudgetScope.ENTERPRISE)
                .budgetEntityName("example-repository-name")
                .user("octocat")
                .consumedAmount(1.5)
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetProductSku("actions_linux")
                .budgetType(GitHubBudgetBudgetType.PRODUCT_PRICING)
                .budgetAlerting(createBudgetBudgetBudgetAlerting())
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCreateBudgetBudgetBudgetAlerting createBudgetBudgetBudgetAlerting() {
        return GitHubCreateBudgetBudgetBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubCreateBudgetPayload createBudgetPayload() {
        return GitHubCreateBudgetPayloadBuilder.builder()
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetAlerting(createBudgetPayloadBudgetAlerting())
                .budgetScope(GitHubCreateBudgetPayloadBudgetScope.ENTERPRISE)
                .budgetEntityName("budget_entity_name")
                .budgetType(GitHubCreateBudgetPayloadBudgetType.BUNDLE_PRICING)
                .budgetProductSku("budget_product_sku")
                .user("user")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCreateBudgetPayloadBudgetAlerting createBudgetPayloadBudgetAlerting() {
        return GitHubCreateBudgetPayloadBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubCreateCostCenterPayload createCostCenterPayload() {
        return GitHubCreateCostCenterPayloadBuilder.builder()
                .name("name")
                .aiCreditPoolEnabled(true)
                .build();
    }

    public static GitHubCreateCostCenterResponse createCostCenterResponse() {
        return GitHubCreateCostCenterResponseBuilder.builder()
                .id("id")
                .name("name")
                .azureSubscription("azure_subscription")
                .state(GitHubCreateCostCenterResponseState.ACTIVE)
                .resources(List.of(createCostCenterResponseResource()))
                .aiCreditPoolEnabled(true)
                .aiCreditPoolState(createCostCenterResponseAiCreditPoolState())
                .build();
    }

    public static GitHubCreateCostCenterResponseAiCreditPoolState createCostCenterResponseAiCreditPoolState() {
        return GitHubCreateCostCenterResponseAiCreditPoolStateBuilder.builder()
                .targetAmount(1.5)
                .currentAmount(1.5)
                .build();
    }

    public static GitHubCreateCostCenterResponseResource createCostCenterResponseResource() {
        return GitHubCreateCostCenterResponseResourceBuilder.builder()
                .type("type")
                .name("name")
                .build();
    }

    public static GitHubCreateOrganizationBudgetBudgetAlerting createOrganizationBudgetBudgetAlerting() {
        return GitHubCreateOrganizationBudgetBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubCreateOrganizationBudgetPayload createOrganizationBudgetPayload() {
        return GitHubCreateOrganizationBudgetPayloadBuilder.builder()
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetAlerting(createOrganizationBudgetBudgetAlerting())
                .budgetScope(GitHubCreateOrganizationBudgetBudgetScope.ORGANIZATION)
                .budgetEntityName("budget_entity_name")
                .budgetType(GitHubCreateOrganizationBudgetBudgetType.BUNDLE_PRICING)
                .budgetProductSku("budget_product_sku")
                .user("user")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubCreateUsageReportExportPayload createUsageReportExportPayload() {
        return GitHubCreateUsageReportExportPayloadBuilder.builder()
                .reportType(GitHubCreateUsageReportExportPayloadReportType.DETAILED)
                .startDate(LocalDate.parse("2026-01-01"))
                .endDate(LocalDate.parse("2026-01-01"))
                .sendEmail(true)
                .build();
    }

    public static GitHubDeleteBudget deleteBudget() {
        return GitHubDeleteBudgetBuilder.builder().message("message").id("id").build();
    }

    public static GitHubDeleteCostCenter deleteCostCenter() {
        return GitHubDeleteCostCenterBuilder.builder()
                .message("message")
                .id("id")
                .name("name")
                .costCenterState(GitHubDeleteCostCenterState.COST_CENTER_ARCHIVED)
                .build();
    }

    public static GitHubGetAllBudgets getAllBudgets() {
        return GitHubGetAllBudgetsBuilder.builder()
                .budgets(List.of(budget()))
                .user("user")
                .effectiveBudget(getAllBudgetsEffectiveBudget())
                .hasNextPage(true)
                .totalCount(1)
                .build();
    }

    public static GitHubGetAllBudgetsEffectiveBudget getAllBudgetsEffectiveBudget() {
        return GitHubGetAllBudgetsEffectiveBudgetBuilder.builder()
                .id("id")
                .budgetAmount(1)
                .consumedAmount(1.5)
                .build();
    }

    public static GitHubGetAllBudgetsFilter getAllBudgetsFilter() {
        return GitHubGetAllBudgetsFilterBuilder.builder()
                .scope(GitHubGetAllBudgetsScope.ENTERPRISE)
                .user("user")
                .build();
    }

    public static GitHubGetAllBudgetsOrgFilter getAllBudgetsOrgFilter() {
        return GitHubGetAllBudgetsOrgFilterBuilder.builder()
                .scope(GitHubGetAllBudgetsOrgScope.ENTERPRISE)
                .user("user")
                .build();
    }

    public static GitHubGetAllCostCenters getAllCostCenters() {
        return GitHubGetAllCostCentersBuilder.builder()
                .costCenters(List.of(getAllCostCentersCostCenter()))
                .build();
    }

    public static GitHubGetAllCostCentersCostCenter getAllCostCentersCostCenter() {
        return GitHubGetAllCostCentersCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .state(GitHubGetAllCostCentersCostCenterState.ACTIVE)
                .azureSubscription("azure_subscription")
                .aiCreditPoolEnabled(true)
                .aiCreditPoolState(getAllCostCentersCostCenterAiCreditPoolState())
                .resources(List.of(getAllCostCentersCostCenterResource()))
                .build();
    }

    public static GitHubGetAllCostCentersCostCenterAiCreditPoolState getAllCostCentersCostCenterAiCreditPoolState() {
        return GitHubGetAllCostCentersCostCenterAiCreditPoolStateBuilder.builder()
                .targetAmount(1.5)
                .currentAmount(1.5)
                .build();
    }

    public static GitHubGetAllCostCentersCostCenterResource getAllCostCentersCostCenterResource() {
        return GitHubGetAllCostCentersCostCenterResourceBuilder.builder()
                .type("type")
                .name("name")
                .build();
    }

    public static GitHubGetAllCostCentersFilter getAllCostCentersFilter() {
        return GitHubGetAllCostCentersFilterBuilder.builder()
                .state(GitHubGetAllCostCentersState.ACTIVE)
                .build();
    }

    public static GitHubGetBudget getBudget() {
        return GitHubGetBudgetBuilder.builder()
                .id("id")
                .budgetScope(GitHubGetBudgetBudgetScope.ENTERPRISE)
                .budgetEntityName("octocat/hello-world")
                .budgetEntityId("550e8400-e29b-41d4-a716-446655440000")
                .user("octocat")
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetProductSku("actions_linux")
                .budgetType(GitHubGetBudgetBudgetType.PRODUCT_PRICING)
                .budgetAlerting(getBudgetBudgetAlerting())
                .consumedAmount(1.5)
                .budgetThresholds(Map.of("key", List.of("value")))
                .hasNextPage(true)
                .build();
    }

    public static GitHubGetBudgetBudgetAlerting getBudgetBudgetAlerting() {
        return GitHubGetBudgetBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubGetBudgetUserStates getBudgetUserStates() {
        return GitHubGetBudgetUserStatesBuilder.builder()
                .userStates(List.of(getBudgetUserStatesUserState()))
                .hasNextPage(true)
                .totalCount(1)
                .build();
    }

    public static GitHubGetBudgetUserStatesFilter getBudgetUserStatesFilter() {
        return GitHubGetBudgetUserStatesFilterBuilder.builder()
                .sortOrder(GitHubGetBudgetUserStatesSortOrder.DESCENDING)
                .user("user")
                .thresholdLowerBound(1)
                .thresholdUpperBound(1)
                .build();
    }

    public static GitHubGetBudgetUserStatesUserState getBudgetUserStatesUserState() {
        return GitHubGetBudgetUserStatesUserStateBuilder.builder()
                .user("user")
                .consumedAmount(1.5)
                .targetAmount(1.5)
                .overrideBudgetId("override_budget_id")
                .build();
    }

    public static GitHubGetCostCenter getCostCenter() {
        return GitHubGetCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .azureSubscription("azure_subscription")
                .state(GitHubGetCostCenterState.ACTIVE)
                .resources(List.of(getCostCenterResource()))
                .hasNextPage(true)
                .aiCreditPoolEnabled(true)
                .aiCreditPoolState(getCostCenterAiCreditPoolState())
                .build();
    }

    public static GitHubGetCostCenterAiCreditPoolState getCostCenterAiCreditPoolState() {
        return GitHubGetCostCenterAiCreditPoolStateBuilder.builder()
                .targetAmount(1.5)
                .currentAmount(1.5)
                .build();
    }

    public static GitHubGetCostCenterMembershipFilter getCostCenterMembershipFilter() {
        return GitHubGetCostCenterMembershipFilterBuilder.builder()
                .resourceType(GitHubGetCostCenterMembershipResourceType.USER)
                .name("name")
                .build();
    }

    public static GitHubGetCostCenterResource getCostCenterResource() {
        return GitHubGetCostCenterResourceBuilder.builder()
                .type("type")
                .name("name")
                .build();
    }

    public static GitHubGetGithubAdvancedSecurityBillingOrgFilter getGithubAdvancedSecurityBillingOrgFilter() {
        return GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder.builder()
                .advancedSecurityProduct(GitHubGetAdvancedSecurityBillingOrgProduct.CODE_SECURITY)
                .build();
    }

    public static GitHubGetGithubBillingAiCreditUsageReportGheFilter getGithubBillingAiCreditUsageReportGheFilter() {
        return GitHubGetGithubBillingAiCreditUsageReportGheFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .organization("organization")
                .user("user")
                .model("model")
                .product("product")
                .costCenterId("cost_center_id")
                .build();
    }

    public static GitHubGetGithubBillingAiCreditUsageReportOrgFilter getGithubBillingAiCreditUsageReportOrgFilter() {
        return GitHubGetGithubBillingAiCreditUsageReportOrgFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .user("user")
                .model("model")
                .product("product")
                .build();
    }

    public static GitHubGetGithubBillingAiCreditUsageReportUserFilter getGithubBillingAiCreditUsageReportUserFilter() {
        return GitHubGetGithubBillingAiCreditUsageReportUserFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .model("model")
                .product("product")
                .build();
    }

    public static GitHubGetGithubBillingPremiumRequestUsageReportGheFilter
            getGithubBillingPremiumRequestUsageReportGheFilter() {
        return GitHubGetGithubBillingPremiumRequestUsageReportGheFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .organization("organization")
                .user("user")
                .model("model")
                .product("product")
                .costCenterId("cost_center_id")
                .build();
    }

    public static GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter
            getGithubBillingPremiumRequestUsageReportOrgFilter() {
        return GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .user("user")
                .model("model")
                .product("product")
                .build();
    }

    public static GitHubGetGithubBillingPremiumRequestUsageReportUserFilter
            getGithubBillingPremiumRequestUsageReportUserFilter() {
        return GitHubGetGithubBillingPremiumRequestUsageReportUserFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .model("model")
                .product("product")
                .build();
    }

    public static GitHubGetGithubBillingUsageReportGheFilter getGithubBillingUsageReportGheFilter() {
        return GitHubGetGithubBillingUsageReportGheFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .costCenterId("cost_center_id")
                .build();
    }

    public static GitHubGetGithubBillingUsageReportOrgFilter getGithubBillingUsageReportOrgFilter() {
        return GitHubGetGithubBillingUsageReportOrgFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubGetGithubBillingUsageReportUserFilter getGithubBillingUsageReportUserFilter() {
        return GitHubGetGithubBillingUsageReportUserFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .build();
    }

    public static GitHubGetGithubBillingUsageSummaryReportGheFilter getGithubBillingUsageSummaryReportGheFilter() {
        return GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .organization("organization")
                .repository("repository")
                .product("product")
                .sku("sku")
                .costCenterId("cost_center_id")
                .build();
    }

    public static GitHubGetGithubBillingUsageSummaryReportOrgFilter getGithubBillingUsageSummaryReportOrgFilter() {
        return GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .repository("repository")
                .product("product")
                .sku("sku")
                .build();
    }

    public static GitHubGetGithubBillingUsageSummaryReportUserFilter getGithubBillingUsageSummaryReportUserFilter() {
        return GitHubGetGithubBillingUsageSummaryReportUserFilterBuilder.builder()
                .year(1)
                .month(1)
                .day(1)
                .repository("repository")
                .product("product")
                .sku("sku")
                .build();
    }

    public static GitHubRemoveResourceFromCostCenterPayload removeResourceFromCostCenterPayload() {
        return GitHubRemoveResourceFromCostCenterPayloadBuilder.builder()
                .users(List.of("user"))
                .build();
    }

    public static GitHubRemoveResourceFromCostCenterResponse removeResourceFromCostCenterResponse() {
        return GitHubRemoveResourceFromCostCenterResponseBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubUpdateBudget updateBudget() {
        return GitHubUpdateBudgetBuilder.builder()
                .message("message")
                .budget(updateBudgetBudget())
                .build();
    }

    public static GitHubUpdateBudgetBudget updateBudgetBudget() {
        return GitHubUpdateBudgetBudgetBuilder.builder()
                .id("id")
                .budgetScope(GitHubBudgetBudgetScope.ENTERPRISE)
                .budgetEntityName("example-repository-name")
                .user("octocat")
                .consumedAmount(1.5)
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetProductSku("actions_linux")
                .budgetType(GitHubBudgetBudgetType.PRODUCT_PRICING)
                .budgetAlerting(updateBudgetBudgetBudgetAlerting())
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitHubUpdateBudgetBudgetBudgetAlerting updateBudgetBudgetBudgetAlerting() {
        return GitHubUpdateBudgetBudgetBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubUpdateBudgetOrgPayload updateBudgetOrgPayload() {
        return GitHubUpdateBudgetOrgPayloadBuilder.builder()
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetAlerting(createOrganizationBudgetBudgetAlerting())
                .expiresAt(OptionalNull.of(GitHubUpdateBudgetOrgExpiresAt.of(LocalDate.parse("2026-01-01"))))
                .build();
    }

    public static GitHubUpdateBudgetPayload updateBudgetPayload() {
        return GitHubUpdateBudgetPayloadBuilder.builder()
                .budgetAmount(1)
                .preventFurtherUsage(true)
                .budgetAlerting(updateBudgetPayloadBudgetAlerting())
                .expiresAt(OptionalNull.of(GitHubUpdateBudgetExpiresAt.of(LocalDate.parse("2026-01-01"))))
                .build();
    }

    public static GitHubUpdateBudgetPayloadBudgetAlerting updateBudgetPayloadBudgetAlerting() {
        return GitHubUpdateBudgetPayloadBudgetAlertingBuilder.builder()
                .willAlert(true)
                .alertRecipients(List.of("alert_recipient"))
                .build();
    }

    public static GitHubUpdateCostCenter updateCostCenter() {
        return GitHubUpdateCostCenterBuilder.builder()
                .id("id")
                .name("name")
                .azureSubscription("azure_subscription")
                .state(GitHubUpdateCostCenterState.ACTIVE)
                .resources(List.of(updateCostCenterResource()))
                .aiCreditPoolEnabled(true)
                .aiCreditPoolState(updateCostCenterAiCreditPoolState())
                .build();
    }

    public static GitHubUpdateCostCenterAiCreditPoolState updateCostCenterAiCreditPoolState() {
        return GitHubUpdateCostCenterAiCreditPoolStateBuilder.builder()
                .targetAmount(1.5)
                .currentAmount(1.5)
                .build();
    }

    public static GitHubUpdateCostCenterPayload updateCostCenterPayload() {
        return GitHubUpdateCostCenterPayloadBuilder.builder().name("name").build();
    }

    public static GitHubUpdateCostCenterResource updateCostCenterResource() {
        return GitHubUpdateCostCenterResourceBuilder.builder()
                .type("type")
                .name("name")
                .build();
    }

    public static GitHubUsageReportExport usageReportExport() {
        return GitHubUsageReportExportBuilder.builder()
                .id("a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                .reportType(GitHubUsageReportExportReportType.DETAILED)
                .startDate(LocalDate.parse("2026-01-01"))
                .endDate(LocalDate.parse("2026-01-01"))
                .status(GitHubUsageReportExportStatus.PROCESSING)
                .downloadUrls(List.of("download_url"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .actor("monalisa")
                .build();
    }

    public static GitHubUsageReportExportList usageReportExportList() {
        return GitHubUsageReportExportListBuilder.builder()
                .usageReportExports(List.of(usageReportExport()))
                .build();
    }
}
