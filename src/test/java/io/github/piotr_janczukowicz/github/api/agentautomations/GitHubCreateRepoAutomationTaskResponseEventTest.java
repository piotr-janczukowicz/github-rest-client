package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCreateRepoAutomationTaskResponseEventTest
        extends AbstractOpenStringEnumTest<GitHubCreateRepoAutomationTaskResponseEvent> {

    GitHubCreateRepoAutomationTaskResponseEventTest() {
        super(
                GitHubCreateRepoAutomationTaskResponseEvent.class,
                GitHubCreateRepoAutomationTaskResponseEvent::of,
                GitHubCreateRepoAutomationTaskResponseEvent::value,
                "unknown-value",
                GitHubCreateRepoAutomationTaskResponseEvent.UNRECOGNIZED);
    }
}
