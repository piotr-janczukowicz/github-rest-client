package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulesetTargetTest extends AbstractOpenStringEnumTest<GitHubRepositoryRulesetTarget> {

    GitHubRepositoryRulesetTargetTest() {
        super(
                GitHubRepositoryRulesetTarget.class,
                GitHubRepositoryRulesetTarget::of,
                GitHubRepositoryRulesetTarget::value,
                "unknown-value",
                GitHubRepositoryRulesetTarget.UNRECOGNIZED);
    }
}
