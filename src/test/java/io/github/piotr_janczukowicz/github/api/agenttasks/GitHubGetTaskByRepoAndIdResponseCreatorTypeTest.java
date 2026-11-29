package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseCreatorTypeTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByRepoAndIdResponseCreatorType> {

    GitHubGetTaskByRepoAndIdResponseCreatorTypeTest() {
        super(
                GitHubGetTaskByRepoAndIdResponseCreatorType.class,
                GitHubGetTaskByRepoAndIdResponseCreatorType::of,
                GitHubGetTaskByRepoAndIdResponseCreatorType::value,
                "unknown-value",
                GitHubGetTaskByRepoAndIdResponseCreatorType.UNRECOGNIZED);
    }
}
