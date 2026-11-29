package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetAgentMergeEnrollmentResponseAllowedActionTest
        extends AbstractOpenStringEnumTest<GitHubGetAgentMergeEnrollmentResponseAllowedAction> {

    GitHubGetAgentMergeEnrollmentResponseAllowedActionTest() {
        super(
                GitHubGetAgentMergeEnrollmentResponseAllowedAction.class,
                GitHubGetAgentMergeEnrollmentResponseAllowedAction::of,
                GitHubGetAgentMergeEnrollmentResponseAllowedAction::value,
                "unknown-value",
                GitHubGetAgentMergeEnrollmentResponseAllowedAction.UNRECOGNIZED);
    }
}
