package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulesetBypassModeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRulesetBypassMode> {

    GitHubRepositoryRulesetBypassModeTest() {
        super(
                GitHubRepositoryRulesetBypassMode.class,
                GitHubRepositoryRulesetBypassMode::of,
                GitHubRepositoryRulesetBypassMode::value,
                "unknown-value",
                GitHubRepositoryRulesetBypassMode.UNRECOGNIZED);
    }
}
