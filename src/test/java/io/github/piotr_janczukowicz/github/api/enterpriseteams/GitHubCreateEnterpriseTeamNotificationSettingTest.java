package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateEnterpriseTeamNotificationSettingTest
        extends AbstractClosedStringEnumTest<GitHubCreateEnterpriseTeamNotificationSetting> {

    GitHubCreateEnterpriseTeamNotificationSettingTest() {
        super(
                GitHubCreateEnterpriseTeamNotificationSetting.class,
                GitHubCreateEnterpriseTeamNotificationSetting::of,
                GitHubCreateEnterpriseTeamNotificationSetting::value,
                "unknown-value");
    }
}
