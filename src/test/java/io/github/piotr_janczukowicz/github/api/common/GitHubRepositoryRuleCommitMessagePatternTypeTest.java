package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCommitMessagePatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCommitMessagePatternType> {

    GitHubRepositoryRuleCommitMessagePatternTypeTest() {
        super(
                GitHubRepositoryRuleCommitMessagePatternType.class,
                GitHubRepositoryRuleCommitMessagePatternType::of,
                GitHubRepositoryRuleCommitMessagePatternType::value,
                "unknown-value",
                GitHubRepositoryRuleCommitMessagePatternType.UNRECOGNIZED);
    }
}
