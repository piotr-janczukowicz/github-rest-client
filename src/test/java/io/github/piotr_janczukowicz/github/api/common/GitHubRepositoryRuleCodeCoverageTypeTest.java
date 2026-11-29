package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCodeCoverageTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCodeCoverageType> {

    GitHubRepositoryRuleCodeCoverageTypeTest() {
        super(
                GitHubRepositoryRuleCodeCoverageType.class,
                GitHubRepositoryRuleCodeCoverageType::of,
                GitHubRepositoryRuleCodeCoverageType::value,
                "unknown-value",
                GitHubRepositoryRuleCodeCoverageType.UNRECOGNIZED);
    }
}
