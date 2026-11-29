package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSetOrganizationCodeReviewPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubSetOrganizationCodeReviewPolicyState> {

    GitHubSetOrganizationCodeReviewPolicyStateTest() {
        super(
                GitHubSetOrganizationCodeReviewPolicyState.class,
                GitHubSetOrganizationCodeReviewPolicyState::of,
                GitHubSetOrganizationCodeReviewPolicyState::value,
                "unknown-value");
    }
}
