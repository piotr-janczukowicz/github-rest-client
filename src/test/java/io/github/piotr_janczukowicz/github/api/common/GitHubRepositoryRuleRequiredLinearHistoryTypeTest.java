package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleRequiredLinearHistoryTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleRequiredLinearHistoryType> {

    GitHubRepositoryRuleRequiredLinearHistoryTypeTest() {
        super(
                GitHubRepositoryRuleRequiredLinearHistoryType.class,
                GitHubRepositoryRuleRequiredLinearHistoryType::of,
                GitHubRepositoryRuleRequiredLinearHistoryType::value,
                "unknown-value",
                GitHubRepositoryRuleRequiredLinearHistoryType.UNRECOGNIZED);
    }
}
