package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCampaignStateTest extends AbstractOpenStringEnumTest<GitHubCampaignState> {

    GitHubCampaignStateTest() {
        super(
                GitHubCampaignState.class,
                GitHubCampaignState::of,
                GitHubCampaignState::value,
                "unknown-value",
                GitHubCampaignState.UNRECOGNIZED);
    }
}
