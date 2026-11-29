package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubWorkflowRunStatusTest extends AbstractClosedStringEnumTest<GitHubWorkflowRunStatus> {

    GitHubWorkflowRunStatusTest() {
        super(
                GitHubWorkflowRunStatus.class,
                GitHubWorkflowRunStatus::of,
                GitHubWorkflowRunStatus::value,
                "unknown-value");
    }
}
