package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulePatternOperatorTest extends AbstractOpenStringEnumTest<GitHubRepositoryRulePatternOperator> {

    GitHubRepositoryRulePatternOperatorTest() {
        super(
                GitHubRepositoryRulePatternOperator.class,
                GitHubRepositoryRulePatternOperator::of,
                GitHubRepositoryRulePatternOperator::value,
                "unknown-value",
                GitHubRepositoryRulePatternOperator.UNRECOGNIZED);
    }
}
