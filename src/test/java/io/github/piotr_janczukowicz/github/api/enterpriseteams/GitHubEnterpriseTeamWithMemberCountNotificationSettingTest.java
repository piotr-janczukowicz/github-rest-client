package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTeamWithMemberCountNotificationSettingTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTeamWithMemberCountNotificationSetting> {

    GitHubEnterpriseTeamWithMemberCountNotificationSettingTest() {
        super(
                GitHubEnterpriseTeamWithMemberCountNotificationSetting.class,
                GitHubEnterpriseTeamWithMemberCountNotificationSetting::of,
                GitHubEnterpriseTeamWithMemberCountNotificationSetting::value,
                "unknown-value",
                GitHubEnterpriseTeamWithMemberCountNotificationSetting.UNRECOGNIZED);
    }
}
