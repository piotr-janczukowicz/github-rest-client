package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTeamNotificationSettingTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTeamNotificationSetting> {

    GitHubEnterpriseTeamNotificationSettingTest() {
        super(
                GitHubEnterpriseTeamNotificationSetting.class,
                GitHubEnterpriseTeamNotificationSetting::of,
                GitHubEnterpriseTeamNotificationSetting::value,
                "unknown-value",
                GitHubEnterpriseTeamNotificationSetting.UNRECOGNIZED);
    }
}
