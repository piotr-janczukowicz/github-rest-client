package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleBranchNamePatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleBranchNamePatternType> {

    GitHubRepositoryRuleBranchNamePatternTypeTest() {
        super(
                GitHubRepositoryRuleBranchNamePatternType.class,
                GitHubRepositoryRuleBranchNamePatternType::of,
                GitHubRepositoryRuleBranchNamePatternType::value,
                "unknown-value",
                GitHubRepositoryRuleBranchNamePatternType.UNRECOGNIZED);
    }
}
