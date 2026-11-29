package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMarketplaceListingPlanPriceModelTest
        extends AbstractOpenStringEnumTest<GitHubMarketplaceListingPlanPriceModel> {

    GitHubMarketplaceListingPlanPriceModelTest() {
        super(
                GitHubMarketplaceListingPlanPriceModel.class,
                GitHubMarketplaceListingPlanPriceModel::of,
                GitHubMarketplaceListingPlanPriceModel::value,
                "unknown-value",
                GitHubMarketplaceListingPlanPriceModel.UNRECOGNIZED);
    }
}
