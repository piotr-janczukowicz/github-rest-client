package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksForRepoTaskCreatorTypeTest
        extends AbstractOpenStringEnumTest<GitHubListTasksForRepoTaskCreatorType> {

    GitHubListTasksForRepoTaskCreatorTypeTest() {
        super(
                GitHubListTasksForRepoTaskCreatorType.class,
                GitHubListTasksForRepoTaskCreatorType::of,
                GitHubListTasksForRepoTaskCreatorType::value,
                "unknown-value",
                GitHubListTasksForRepoTaskCreatorType.UNRECOGNIZED);
    }
}
