package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListTasksTaskCreatorTypeTest extends AbstractOpenStringEnumTest<GitHubListTasksTaskCreatorType> {

    GitHubListTasksTaskCreatorTypeTest() {
        super(
                GitHubListTasksTaskCreatorType.class,
                GitHubListTasksTaskCreatorType::of,
                GitHubListTasksTaskCreatorType::value,
                "unknown-value",
                GitHubListTasksTaskCreatorType.UNRECOGNIZED);
    }
}
