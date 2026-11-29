package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRuleSuiteEvaluateStatusTest extends AbstractClosedStringEnumTest<GitHubRuleSuiteEvaluateStatus> {

    GitHubRuleSuiteEvaluateStatusTest() {
        super(
                GitHubRuleSuiteEvaluateStatus.class,
                GitHubRuleSuiteEvaluateStatus::of,
                GitHubRuleSuiteEvaluateStatus::value,
                "unknown-value");
    }
}
