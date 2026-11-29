package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetBudgetBudgetScopeTest extends AbstractOpenStringEnumTest<GitHubGetBudgetBudgetScope> {

    GitHubGetBudgetBudgetScopeTest() {
        super(
                GitHubGetBudgetBudgetScope.class,
                GitHubGetBudgetBudgetScope::of,
                GitHubGetBudgetBudgetScope::value,
                "unknown-value",
                GitHubGetBudgetBudgetScope.UNRECOGNIZED);
    }
}
