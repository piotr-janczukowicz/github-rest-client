package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubEnterpriseSecurityProductsOverview(
        @Nullable Integer totalRepos,
        @Nullable Integer nonarchivedRepos,
        @Nullable Integer secretScanningEnabledRepos,
        @Nullable Integer secretScanningPushProtectionEnabledRepos,
        @Nullable Integer codeScanningEnabledRepos,
        @Nullable Integer codeScanningPrReviewsEnabledRepos,
        @Nullable Integer codeScanningDefaultSetupEnabledRepos,
        @Nullable Integer codeScanningDefaultSetupEligibleRepos,
        @Nullable Integer dependabotAlertsEnabledRepos,
        @Nullable Integer dependabotSecurityUpdatesEnabledRepos,
        @Nullable Integer dependabotVersionUpdatesEnabledRepos,
        @Nullable Integer advancedSecurityEnabledRepos,
        @Nullable Integer activeCommitters,
        @Nullable Integer purchasedCommitters,
        @Nullable Integer maximumCommitters,
        @Nullable Integer secretProtectionLicenses,
        @Nullable Integer secretProtectionActiveCommitters,
        @Nullable Integer codeSecurityLicenses,
        @Nullable Integer codeSecurityActiveCommitters) {}
