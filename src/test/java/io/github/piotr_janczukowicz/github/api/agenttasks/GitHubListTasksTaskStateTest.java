package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksTaskStateTest extends AbstractOpenStringEnumTest<GitHubListTasksTaskState> {

    GitHubListTasksTaskStateTest() {
        super(
                GitHubListTasksTaskState.class,
                GitHubListTasksTaskState::of,
                GitHubListTasksTaskState::value,
                "unknown-value",
                GitHubListTasksTaskState.UNRECOGNIZED);
    }
}
