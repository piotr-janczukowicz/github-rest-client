package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRuleSuiteResultTest extends AbstractOpenStringEnumTest<GitHubRuleSuiteResult> {

    GitHubRuleSuiteResultTest() {
        super(
                GitHubRuleSuiteResult.class,
                GitHubRuleSuiteResult::of,
                GitHubRuleSuiteResult::value,
                "unknown-value",
                GitHubRuleSuiteResult.UNRECOGNIZED);
    }
}
