package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListTasksDirectionTest extends AbstractClosedStringEnumTest<GitHubListTasksDirection> {

    GitHubListTasksDirectionTest() {
        super(
                GitHubListTasksDirection.class,
                GitHubListTasksDirection::of,
                GitHubListTasksDirection::value,
                "unknown-value");
    }
}
