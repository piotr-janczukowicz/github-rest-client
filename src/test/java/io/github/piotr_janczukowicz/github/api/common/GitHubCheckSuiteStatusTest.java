package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCheckSuiteStatusTest extends AbstractOpenStringEnumTest<GitHubCheckSuiteStatus> {

    GitHubCheckSuiteStatusTest() {
        super(
                GitHubCheckSuiteStatus.class,
                GitHubCheckSuiteStatus::of,
                GitHubCheckSuiteStatus::value,
                "unknown-value",
                GitHubCheckSuiteStatus.UNRECOGNIZED);
    }
}
