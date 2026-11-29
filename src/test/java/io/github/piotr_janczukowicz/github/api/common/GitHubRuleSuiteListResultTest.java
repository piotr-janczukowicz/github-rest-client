package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRuleSuiteListResultTest extends AbstractClosedStringEnumTest<GitHubRuleSuiteListResult> {

    GitHubRuleSuiteListResultTest() {
        super(
                GitHubRuleSuiteListResult.class,
                GitHubRuleSuiteListResult::of,
                GitHubRuleSuiteListResult::value,
                "unknown-value");
    }
}
