package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPutAgentMergeEnrollmentResponseAllowedActionTest
        extends AbstractOpenStringEnumTest<GitHubPutAgentMergeEnrollmentResponseAllowedAction> {

    GitHubPutAgentMergeEnrollmentResponseAllowedActionTest() {
        super(
                GitHubPutAgentMergeEnrollmentResponseAllowedAction.class,
                GitHubPutAgentMergeEnrollmentResponseAllowedAction::of,
                GitHubPutAgentMergeEnrollmentResponseAllowedAction::value,
                "unknown-value",
                GitHubPutAgentMergeEnrollmentResponseAllowedAction.UNRECOGNIZED);
    }
}
