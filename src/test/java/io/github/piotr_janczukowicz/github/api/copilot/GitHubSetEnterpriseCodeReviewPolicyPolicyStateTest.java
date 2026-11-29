package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSetEnterpriseCodeReviewPolicyPolicyStateTest
        extends AbstractClosedStringEnumTest<GitHubSetEnterpriseCodeReviewPolicyPolicyState> {

    GitHubSetEnterpriseCodeReviewPolicyPolicyStateTest() {
        super(
                GitHubSetEnterpriseCodeReviewPolicyPolicyState.class,
                GitHubSetEnterpriseCodeReviewPolicyPolicyState::of,
                GitHubSetEnterpriseCodeReviewPolicyPolicyState::value,
                "unknown-value");
    }
}
