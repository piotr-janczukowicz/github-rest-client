package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubBudgetBudgetScopeTest extends AbstractOpenStringEnumTest<GitHubBudgetBudgetScope> {

    GitHubBudgetBudgetScopeTest() {
        super(
                GitHubBudgetBudgetScope.class,
                GitHubBudgetBudgetScope::of,
                GitHubBudgetBudgetScope::value,
                "unknown-value",
                GitHubBudgetBudgetScope.UNRECOGNIZED);
    }
}
