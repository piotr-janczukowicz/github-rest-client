package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsRuleParamsActorTypeTest extends AbstractOpenStringEnumTest<GitHubActionsRuleParamsActorType> {

    GitHubActionsRuleParamsActorTypeTest() {
        super(
                GitHubActionsRuleParamsActorType.class,
                GitHubActionsRuleParamsActorType::of,
                GitHubActionsRuleParamsActorType::value,
                "unknown-value",
                GitHubActionsRuleParamsActorType.UNRECOGNIZED);
    }
}
