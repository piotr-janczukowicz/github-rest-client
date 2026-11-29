package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateRepoAutomationTaskEventTest
        extends AbstractClosedStringEnumTest<GitHubCreateRepoAutomationTaskEvent> {

    GitHubCreateRepoAutomationTaskEventTest() {
        super(
                GitHubCreateRepoAutomationTaskEvent.class,
                GitHubCreateRepoAutomationTaskEvent::of,
                GitHubCreateRepoAutomationTaskEvent::value,
                "unknown-value");
    }
}
