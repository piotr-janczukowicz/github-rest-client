package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulesetBypassActorTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRulesetBypassActorType> {

    GitHubRepositoryRulesetBypassActorTypeTest() {
        super(
                GitHubRepositoryRulesetBypassActorType.class,
                GitHubRepositoryRulesetBypassActorType::of,
                GitHubRepositoryRulesetBypassActorType::value,
                "unknown-value",
                GitHubRepositoryRulesetBypassActorType.UNRECOGNIZED);
    }
}
