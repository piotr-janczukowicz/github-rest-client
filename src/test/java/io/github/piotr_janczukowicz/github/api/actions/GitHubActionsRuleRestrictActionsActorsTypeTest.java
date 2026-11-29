package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsRuleRestrictActionsActorsTypeTest
        extends AbstractOpenStringEnumTest<GitHubActionsRuleRestrictActionsActorsType> {

    GitHubActionsRuleRestrictActionsActorsTypeTest() {
        super(
                GitHubActionsRuleRestrictActionsActorsType.class,
                GitHubActionsRuleRestrictActionsActorsType::of,
                GitHubActionsRuleRestrictActionsActorsType::value,
                "unknown-value",
                GitHubActionsRuleRestrictActionsActorsType.UNRECOGNIZED);
    }
}
