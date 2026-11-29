package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleTagNamePatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleTagNamePatternType> {

    GitHubRepositoryRuleTagNamePatternTypeTest() {
        super(
                GitHubRepositoryRuleTagNamePatternType.class,
                GitHubRepositoryRuleTagNamePatternType::of,
                GitHubRepositoryRuleTagNamePatternType::value,
                "unknown-value",
                GitHubRepositoryRuleTagNamePatternType.UNRECOGNIZED);
    }
}
