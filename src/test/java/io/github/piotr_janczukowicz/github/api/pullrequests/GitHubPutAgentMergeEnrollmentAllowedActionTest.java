package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPutAgentMergeEnrollmentAllowedActionTest
        extends AbstractClosedStringEnumTest<GitHubPutAgentMergeEnrollmentAllowedAction> {

    GitHubPutAgentMergeEnrollmentAllowedActionTest() {
        super(
                GitHubPutAgentMergeEnrollmentAllowedAction.class,
                GitHubPutAgentMergeEnrollmentAllowedAction::of,
                GitHubPutAgentMergeEnrollmentAllowedAction::value,
                "unknown-value");
    }
}
