package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotOrganizationFeatureSettingTest
        extends AbstractOpenStringEnumTest<GitHubCopilotOrganizationFeatureSetting> {

    GitHubCopilotOrganizationFeatureSettingTest() {
        super(
                GitHubCopilotOrganizationFeatureSetting.class,
                GitHubCopilotOrganizationFeatureSetting::of,
                GitHubCopilotOrganizationFeatureSetting::value,
                "unknown-value",
                GitHubCopilotOrganizationFeatureSetting.UNRECOGNIZED);
    }
}
