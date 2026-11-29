package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleParamsActorTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleParamsActorType> {

    GitHubRepositoryRuleParamsActorTypeTest() {
        super(
                GitHubRepositoryRuleParamsActorType.class,
                GitHubRepositoryRuleParamsActorType::of,
                GitHubRepositoryRuleParamsActorType::value,
                "unknown-value",
                GitHubRepositoryRuleParamsActorType.UNRECOGNIZED);
    }
}
