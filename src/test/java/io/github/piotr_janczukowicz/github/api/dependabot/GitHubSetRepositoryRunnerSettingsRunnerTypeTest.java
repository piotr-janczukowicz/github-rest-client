package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSetRepositoryRunnerSettingsRunnerTypeTest
        extends AbstractClosedStringEnumTest<GitHubSetRepositoryRunnerSettingsRunnerType> {

    GitHubSetRepositoryRunnerSettingsRunnerTypeTest() {
        super(
                GitHubSetRepositoryRunnerSettingsRunnerType.class,
                GitHubSetRepositoryRunnerSettingsRunnerType::of,
                GitHubSetRepositoryRunnerSettingsRunnerType::value,
                "unknown-value");
    }
}
