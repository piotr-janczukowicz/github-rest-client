package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotOrganizationSeatManagementSettingTest
        extends AbstractOpenStringEnumTest<GitHubCopilotOrganizationSeatManagementSetting> {

    GitHubCopilotOrganizationSeatManagementSettingTest() {
        super(
                GitHubCopilotOrganizationSeatManagementSetting.class,
                GitHubCopilotOrganizationSeatManagementSetting::of,
                GitHubCopilotOrganizationSeatManagementSetting::value,
                "unknown-value",
                GitHubCopilotOrganizationSeatManagementSetting.UNRECOGNIZED);
    }
}
