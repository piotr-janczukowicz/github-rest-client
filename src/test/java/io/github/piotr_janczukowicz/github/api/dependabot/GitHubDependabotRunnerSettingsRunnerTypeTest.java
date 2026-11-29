package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotRunnerSettingsRunnerTypeTest
        extends AbstractOpenStringEnumTest<GitHubDependabotRunnerSettingsRunnerType> {

    GitHubDependabotRunnerSettingsRunnerTypeTest() {
        super(
                GitHubDependabotRunnerSettingsRunnerType.class,
                GitHubDependabotRunnerSettingsRunnerType::of,
                GitHubDependabotRunnerSettingsRunnerType::value,
                "unknown-value",
                GitHubDependabotRunnerSettingsRunnerType.UNRECOGNIZED);
    }
}
