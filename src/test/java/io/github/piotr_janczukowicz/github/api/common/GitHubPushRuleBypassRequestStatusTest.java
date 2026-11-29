package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPushRuleBypassRequestStatusTest extends AbstractOpenStringEnumTest<GitHubPushRuleBypassRequestStatus> {

    GitHubPushRuleBypassRequestStatusTest() {
        super(
                GitHubPushRuleBypassRequestStatus.class,
                GitHubPushRuleBypassRequestStatus::of,
                GitHubPushRuleBypassRequestStatus::value,
                "unknown-value",
                GitHubPushRuleBypassRequestStatus.UNRECOGNIZED);
    }
}
