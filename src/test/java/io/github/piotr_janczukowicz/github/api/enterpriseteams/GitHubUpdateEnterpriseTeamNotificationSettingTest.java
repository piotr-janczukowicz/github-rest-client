package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseTeamNotificationSettingTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseTeamNotificationSetting> {

    GitHubUpdateEnterpriseTeamNotificationSettingTest() {
        super(
                GitHubUpdateEnterpriseTeamNotificationSetting.class,
                GitHubUpdateEnterpriseTeamNotificationSetting::of,
                GitHubUpdateEnterpriseTeamNotificationSetting::value,
                "unknown-value");
    }
}
