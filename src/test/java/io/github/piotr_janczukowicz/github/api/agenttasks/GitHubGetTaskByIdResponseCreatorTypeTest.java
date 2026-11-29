package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByIdResponseCreatorTypeTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByIdResponseCreatorType> {

    GitHubGetTaskByIdResponseCreatorTypeTest() {
        super(
                GitHubGetTaskByIdResponseCreatorType.class,
                GitHubGetTaskByIdResponseCreatorType::of,
                GitHubGetTaskByIdResponseCreatorType::value,
                "unknown-value",
                GitHubGetTaskByIdResponseCreatorType.UNRECOGNIZED);
    }
}
