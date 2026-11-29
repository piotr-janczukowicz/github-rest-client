package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCreateTaskInRepoResponseCreatorTypeTest
        extends AbstractOpenStringEnumTest<GitHubCreateTaskInRepoResponseCreatorType> {

    GitHubCreateTaskInRepoResponseCreatorTypeTest() {
        super(
                GitHubCreateTaskInRepoResponseCreatorType.class,
                GitHubCreateTaskInRepoResponseCreatorType::of,
                GitHubCreateTaskInRepoResponseCreatorType::value,
                "unknown-value",
                GitHubCreateTaskInRepoResponseCreatorType.UNRECOGNIZED);
    }
}
