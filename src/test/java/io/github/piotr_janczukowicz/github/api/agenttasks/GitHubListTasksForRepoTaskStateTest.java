package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksForRepoTaskStateTest extends AbstractOpenStringEnumTest<GitHubListTasksForRepoTaskState> {

    GitHubListTasksForRepoTaskStateTest() {
        super(
                GitHubListTasksForRepoTaskState.class,
                GitHubListTasksForRepoTaskState::of,
                GitHubListTasksForRepoTaskState::value,
                "unknown-value",
                GitHubListTasksForRepoTaskState.UNRECOGNIZED);
    }
}
