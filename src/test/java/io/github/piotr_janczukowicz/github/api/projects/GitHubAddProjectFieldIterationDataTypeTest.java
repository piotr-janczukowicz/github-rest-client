package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAddProjectFieldIterationDataTypeTest
        extends AbstractClosedStringEnumTest<GitHubAddProjectFieldIterationDataType> {

    GitHubAddProjectFieldIterationDataTypeTest() {
        super(
                GitHubAddProjectFieldIterationDataType.class,
                GitHubAddProjectFieldIterationDataType::of,
                GitHubAddProjectFieldIterationDataType::value,
                "unknown-value");
    }
}
