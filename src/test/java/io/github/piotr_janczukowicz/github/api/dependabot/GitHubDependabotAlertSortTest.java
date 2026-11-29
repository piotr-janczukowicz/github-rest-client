package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDependabotAlertSortTest extends AbstractClosedStringEnumTest<GitHubDependabotAlertSort> {

    GitHubDependabotAlertSortTest() {
        super(
                GitHubDependabotAlertSort.class,
                GitHubDependabotAlertSort::of,
                GitHubDependabotAlertSort::value,
                "unknown-value");
    }
}
