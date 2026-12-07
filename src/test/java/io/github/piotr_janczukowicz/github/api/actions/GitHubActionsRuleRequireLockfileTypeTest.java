package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsRuleRequireLockfileTypeTest
        extends AbstractOpenStringEnumTest<GitHubActionsRuleRequireLockfileType> {

    GitHubActionsRuleRequireLockfileTypeTest() {
        super(
                GitHubActionsRuleRequireLockfileType.class,
                GitHubActionsRuleRequireLockfileType::of,
                GitHubActionsRuleRequireLockfileType::value,
                "unknown-value",
                GitHubActionsRuleRequireLockfileType.UNRECOGNIZED);
    }
}
