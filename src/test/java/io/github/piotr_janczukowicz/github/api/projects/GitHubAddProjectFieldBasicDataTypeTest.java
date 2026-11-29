package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAddProjectFieldBasicDataTypeTest extends AbstractClosedStringEnumTest<GitHubAddProjectFieldBasicDataType> {

    GitHubAddProjectFieldBasicDataTypeTest() {
        super(
                GitHubAddProjectFieldBasicDataType.class,
                GitHubAddProjectFieldBasicDataType::of,
                GitHubAddProjectFieldBasicDataType::value,
                "unknown-value");
    }
}
