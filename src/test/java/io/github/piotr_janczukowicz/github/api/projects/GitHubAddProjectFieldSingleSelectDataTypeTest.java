package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAddProjectFieldSingleSelectDataTypeTest
        extends AbstractClosedStringEnumTest<GitHubAddProjectFieldSingleSelectDataType> {

    GitHubAddProjectFieldSingleSelectDataTypeTest() {
        super(
                GitHubAddProjectFieldSingleSelectDataType.class,
                GitHubAddProjectFieldSingleSelectDataType::of,
                GitHubAddProjectFieldSingleSelectDataType::value,
                "unknown-value");
    }
}
