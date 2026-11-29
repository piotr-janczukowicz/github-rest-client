package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectFieldDataTypeTest extends AbstractOpenStringEnumTest<GitHubProjectFieldDataType> {

    GitHubProjectFieldDataTypeTest() {
        super(
                GitHubProjectFieldDataType.class,
                GitHubProjectFieldDataType::of,
                GitHubProjectFieldDataType::value,
                "unknown-value",
                GitHubProjectFieldDataType.UNRECOGNIZED);
    }
}
