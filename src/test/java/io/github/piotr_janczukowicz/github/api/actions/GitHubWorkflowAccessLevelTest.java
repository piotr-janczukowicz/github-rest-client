package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWorkflowAccessLevelTest extends AbstractOpenStringEnumTest<GitHubWorkflowAccessLevel> {

    GitHubWorkflowAccessLevelTest() {
        super(
                GitHubWorkflowAccessLevel.class,
                GitHubWorkflowAccessLevel::of,
                GitHubWorkflowAccessLevel::value,
                "unknown-value",
                GitHubWorkflowAccessLevel.UNRECOGNIZED);
    }
}
