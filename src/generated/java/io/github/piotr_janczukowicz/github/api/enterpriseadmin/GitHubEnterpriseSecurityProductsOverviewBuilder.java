package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseSecurityProductsOverviewBuilder {

    private Integer totalRepos;
    private Integer nonarchivedRepos;
    private Integer secretScanningEnabledRepos;
    private Integer secretScanningPushProtectionEnabledRepos;
    private Integer codeScanningEnabledRepos;
    private Integer codeScanningPrReviewsEnabledRepos;
    private Integer codeScanningDefaultSetupEnabledRepos;
    private Integer codeScanningDefaultSetupEligibleRepos;
    private Integer dependabotAlertsEnabledRepos;
    private Integer dependabotSecurityUpdatesEnabledRepos;
    private Integer dependabotVersionUpdatesEnabledRepos;
    private Integer advancedSecurityEnabledRepos;
    private Integer activeCommitters;
    private Integer purchasedCommitters;
    private Integer maximumCommitters;
    private Integer secretProtectionLicenses;
    private Integer secretProtectionActiveCommitters;
    private Integer codeSecurityLicenses;
    private Integer codeSecurityActiveCommitters;

    private GitHubEnterpriseSecurityProductsOverviewBuilder() {}

    public static GitHubEnterpriseSecurityProductsOverviewBuilder builder() {
        return new GitHubEnterpriseSecurityProductsOverviewBuilder();
    }

    public static GitHubEnterpriseSecurityProductsOverviewBuilder builder(final GitHubEnterpriseSecurityProductsOverview from) {
        return new GitHubEnterpriseSecurityProductsOverviewBuilder()
                .totalRepos(from.totalRepos())
                .nonarchivedRepos(from.nonarchivedRepos())
                .secretScanningEnabledRepos(from.secretScanningEnabledRepos())
                .secretScanningPushProtectionEnabledRepos(from.secretScanningPushProtectionEnabledRepos())
                .codeScanningEnabledRepos(from.codeScanningEnabledRepos())
                .codeScanningPrReviewsEnabledRepos(from.codeScanningPrReviewsEnabledRepos())
                .codeScanningDefaultSetupEnabledRepos(from.codeScanningDefaultSetupEnabledRepos())
                .codeScanningDefaultSetupEligibleRepos(from.codeScanningDefaultSetupEligibleRepos())
                .dependabotAlertsEnabledRepos(from.dependabotAlertsEnabledRepos())
                .dependabotSecurityUpdatesEnabledRepos(from.dependabotSecurityUpdatesEnabledRepos())
                .dependabotVersionUpdatesEnabledRepos(from.dependabotVersionUpdatesEnabledRepos())
                .advancedSecurityEnabledRepos(from.advancedSecurityEnabledRepos())
                .activeCommitters(from.activeCommitters())
                .purchasedCommitters(from.purchasedCommitters())
                .maximumCommitters(from.maximumCommitters())
                .secretProtectionLicenses(from.secretProtectionLicenses())
                .secretProtectionActiveCommitters(from.secretProtectionActiveCommitters())
                .codeSecurityLicenses(from.codeSecurityLicenses())
                .codeSecurityActiveCommitters(from.codeSecurityActiveCommitters());
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder totalRepos(final Integer totalRepos) {
        this.totalRepos = totalRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder nonarchivedRepos(final Integer nonarchivedRepos) {
        this.nonarchivedRepos = nonarchivedRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder secretScanningEnabledRepos(final Integer secretScanningEnabledRepos) {
        this.secretScanningEnabledRepos = secretScanningEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder secretScanningPushProtectionEnabledRepos(final Integer secretScanningPushProtectionEnabledRepos) {
        this.secretScanningPushProtectionEnabledRepos = secretScanningPushProtectionEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder codeScanningEnabledRepos(final Integer codeScanningEnabledRepos) {
        this.codeScanningEnabledRepos = codeScanningEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder codeScanningPrReviewsEnabledRepos(final Integer codeScanningPrReviewsEnabledRepos) {
        this.codeScanningPrReviewsEnabledRepos = codeScanningPrReviewsEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder codeScanningDefaultSetupEnabledRepos(final Integer codeScanningDefaultSetupEnabledRepos) {
        this.codeScanningDefaultSetupEnabledRepos = codeScanningDefaultSetupEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder codeScanningDefaultSetupEligibleRepos(final Integer codeScanningDefaultSetupEligibleRepos) {
        this.codeScanningDefaultSetupEligibleRepos = codeScanningDefaultSetupEligibleRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder dependabotAlertsEnabledRepos(final Integer dependabotAlertsEnabledRepos) {
        this.dependabotAlertsEnabledRepos = dependabotAlertsEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder dependabotSecurityUpdatesEnabledRepos(final Integer dependabotSecurityUpdatesEnabledRepos) {
        this.dependabotSecurityUpdatesEnabledRepos = dependabotSecurityUpdatesEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder dependabotVersionUpdatesEnabledRepos(final Integer dependabotVersionUpdatesEnabledRepos) {
        this.dependabotVersionUpdatesEnabledRepos = dependabotVersionUpdatesEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder advancedSecurityEnabledRepos(final Integer advancedSecurityEnabledRepos) {
        this.advancedSecurityEnabledRepos = advancedSecurityEnabledRepos;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder activeCommitters(final Integer activeCommitters) {
        this.activeCommitters = activeCommitters;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder purchasedCommitters(final Integer purchasedCommitters) {
        this.purchasedCommitters = purchasedCommitters;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder maximumCommitters(final Integer maximumCommitters) {
        this.maximumCommitters = maximumCommitters;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder secretProtectionLicenses(final Integer secretProtectionLicenses) {
        this.secretProtectionLicenses = secretProtectionLicenses;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder secretProtectionActiveCommitters(final Integer secretProtectionActiveCommitters) {
        this.secretProtectionActiveCommitters = secretProtectionActiveCommitters;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder codeSecurityLicenses(final Integer codeSecurityLicenses) {
        this.codeSecurityLicenses = codeSecurityLicenses;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverviewBuilder codeSecurityActiveCommitters(final Integer codeSecurityActiveCommitters) {
        this.codeSecurityActiveCommitters = codeSecurityActiveCommitters;
        return this;
    }

    public GitHubEnterpriseSecurityProductsOverview build() {
        return new GitHubEnterpriseSecurityProductsOverview(totalRepos, nonarchivedRepos, secretScanningEnabledRepos, secretScanningPushProtectionEnabledRepos, codeScanningEnabledRepos, codeScanningPrReviewsEnabledRepos, codeScanningDefaultSetupEnabledRepos, codeScanningDefaultSetupEligibleRepos, dependabotAlertsEnabledRepos, dependabotSecurityUpdatesEnabledRepos, dependabotVersionUpdatesEnabledRepos, advancedSecurityEnabledRepos, activeCommitters, purchasedCommitters, maximumCommitters, secretProtectionLicenses, secretProtectionActiveCommitters, codeSecurityLicenses, codeSecurityActiveCommitters);
    }
}
