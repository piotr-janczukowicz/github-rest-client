package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleNonFastForwardTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleNonFastForwardType> {

    GitHubRepositoryRuleNonFastForwardTypeTest() {
        super(
                GitHubRepositoryRuleNonFastForwardType.class,
                GitHubRepositoryRuleNonFastForwardType::of,
                GitHubRepositoryRuleNonFastForwardType::value,
                "unknown-value",
                GitHubRepositoryRuleNonFastForwardType.UNRECOGNIZED);
    }
}
