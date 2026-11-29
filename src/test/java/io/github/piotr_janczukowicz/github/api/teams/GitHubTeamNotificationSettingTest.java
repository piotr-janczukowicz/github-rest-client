package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubTeamNotificationSettingTest extends AbstractOpenStringEnumTest<GitHubTeamNotificationSetting> {

    GitHubTeamNotificationSettingTest() {
        super(
                GitHubTeamNotificationSetting.class,
                GitHubTeamNotificationSetting::of,
                GitHubTeamNotificationSetting::value,
                "unknown-value",
                GitHubTeamNotificationSetting.UNRECOGNIZED);
    }
}
