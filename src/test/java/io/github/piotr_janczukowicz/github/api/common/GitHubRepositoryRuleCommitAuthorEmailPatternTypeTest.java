package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCommitAuthorEmailPatternTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCommitAuthorEmailPatternType> {

    GitHubRepositoryRuleCommitAuthorEmailPatternTypeTest() {
        super(
                GitHubRepositoryRuleCommitAuthorEmailPatternType.class,
                GitHubRepositoryRuleCommitAuthorEmailPatternType::of,
                GitHubRepositoryRuleCommitAuthorEmailPatternType::value,
                "unknown-value",
                GitHubRepositoryRuleCommitAuthorEmailPatternType.UNRECOGNIZED);
    }
}
