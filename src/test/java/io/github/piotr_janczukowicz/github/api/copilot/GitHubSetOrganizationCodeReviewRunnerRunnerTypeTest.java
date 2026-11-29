package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSetOrganizationCodeReviewRunnerRunnerTypeTest
        extends AbstractClosedStringEnumTest<GitHubSetOrganizationCodeReviewRunnerRunnerType> {

    GitHubSetOrganizationCodeReviewRunnerRunnerTypeTest() {
        super(
                GitHubSetOrganizationCodeReviewRunnerRunnerType.class,
                GitHubSetOrganizationCodeReviewRunnerRunnerType::of,
                GitHubSetOrganizationCodeReviewRunnerRunnerType::value,
                "unknown-value");
    }
}
