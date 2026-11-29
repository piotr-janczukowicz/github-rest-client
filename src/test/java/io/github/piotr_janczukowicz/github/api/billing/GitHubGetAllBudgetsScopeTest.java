package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetAllBudgetsScopeTest extends AbstractClosedStringEnumTest<GitHubGetAllBudgetsScope> {

    GitHubGetAllBudgetsScopeTest() {
        super(
                GitHubGetAllBudgetsScope.class,
                GitHubGetAllBudgetsScope::of,
                GitHubGetAllBudgetsScope::value,
                "unknown-value");
    }
}
