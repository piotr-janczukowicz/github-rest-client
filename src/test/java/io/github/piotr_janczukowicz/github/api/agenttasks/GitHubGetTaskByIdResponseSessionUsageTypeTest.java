package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByIdResponseSessionUsageTypeTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByIdResponseSessionUsageType> {

    GitHubGetTaskByIdResponseSessionUsageTypeTest() {
        super(
                GitHubGetTaskByIdResponseSessionUsageType.class,
                GitHubGetTaskByIdResponseSessionUsageType::of,
                GitHubGetTaskByIdResponseSessionUsageType::value,
                "unknown-value",
                GitHubGetTaskByIdResponseSessionUsageType.UNRECOGNIZED);
    }
}
