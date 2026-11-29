package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulesetCurrentUserCanBypassTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRulesetCurrentUserCanBypass> {

    GitHubRepositoryRulesetCurrentUserCanBypassTest() {
        super(
                GitHubRepositoryRulesetCurrentUserCanBypass.class,
                GitHubRepositoryRulesetCurrentUserCanBypass::of,
                GitHubRepositoryRulesetCurrentUserCanBypass::value,
                "unknown-value",
                GitHubRepositoryRulesetCurrentUserCanBypass.UNRECOGNIZED);
    }
}
