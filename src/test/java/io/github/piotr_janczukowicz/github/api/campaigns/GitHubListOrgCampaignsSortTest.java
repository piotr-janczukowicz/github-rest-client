package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgCampaignsSortTest extends AbstractClosedStringEnumTest<GitHubListOrgCampaignsSort> {

    GitHubListOrgCampaignsSortTest() {
        super(
                GitHubListOrgCampaignsSort.class,
                GitHubListOrgCampaignsSort::of,
                GitHubListOrgCampaignsSort::value,
                "unknown-value");
    }
}
