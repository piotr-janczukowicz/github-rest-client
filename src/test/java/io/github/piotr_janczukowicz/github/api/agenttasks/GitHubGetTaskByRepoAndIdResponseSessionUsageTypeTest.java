package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseSessionUsageTypeTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByRepoAndIdResponseSessionUsageType> {

    GitHubGetTaskByRepoAndIdResponseSessionUsageTypeTest() {
        super(
                GitHubGetTaskByRepoAndIdResponseSessionUsageType.class,
                GitHubGetTaskByRepoAndIdResponseSessionUsageType::of,
                GitHubGetTaskByRepoAndIdResponseSessionUsageType::value,
                "unknown-value",
                GitHubGetTaskByRepoAndIdResponseSessionUsageType.UNRECOGNIZED);
    }
}
