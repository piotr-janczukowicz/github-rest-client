package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCommitterEmailPatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCommitterEmailPatternType> {

    GitHubRepositoryRuleCommitterEmailPatternTypeTest() {
        super(
                GitHubRepositoryRuleCommitterEmailPatternType.class,
                GitHubRepositoryRuleCommitterEmailPatternType::of,
                GitHubRepositoryRuleCommitterEmailPatternType::value,
                "unknown-value",
                GitHubRepositoryRuleCommitterEmailPatternType.UNRECOGNIZED);
    }
}
